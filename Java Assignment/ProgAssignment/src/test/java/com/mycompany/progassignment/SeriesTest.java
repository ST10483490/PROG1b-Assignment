/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.progassignment;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Student
 */
public class SeriesTest {
    
    public SeriesTest() {
    }
    
   // Tests that capturing a series stores it in memory
    @Test
    public void testCaptureSeries() {
     Series seriesApp = new Series();
        seriesApp.captureSeriesForTest("101", "Extreme Sports", "12", "10");

        SeriesModel result = seriesApp.searchSeriesForTest("101");
        assertNotNull(result);
        assertEquals("Extreme Sports", result.getSeriesName());
    }

  // Tests for serach Series
    @Test
    public void testSearchSeries() {
    Series seriesApp = new Series();
        seriesApp.captureSeriesForTest("101", "Extreme Sports", "12", "10");

        SeriesModel result = seriesApp.searchSeriesForTest("999");
        assertNull(result);
        
    }

   //Tests for update series
    
    @Test
    public void testUpdateSeries() {
      
        Series seriesApp = new Series();
        seriesApp.captureSeriesForTest("102", "Bargain Hunters", "10", "10");

        boolean updated = seriesApp.updateSeriesForTest("102", "Bargain Hunters", "10", "10");
        assertTrue(updated);

        SeriesModel result = seriesApp.searchSeriesForTest("102");
       assertEquals("Bargain Hunters", result.getSeriesName());
       assertEquals("10", result.getSeriesAge());
       assertEquals("10", result.getSeriesNumberOfEpisodes());
        
    }

      //Tests for Delete series
    @Test
    public void testDeleteSeries() {
      Series seriesApp = new Series();
        seriesApp.captureSeriesForTest("101", "Extreme Sports", "12", "10");

        boolean deleted = seriesApp.deleteSeriesForTest("101");
        assertTrue(deleted);

        SeriesModel result = seriesApp.searchSeriesForTest("101");
        assertNull(result);
    
    
    }

    //Tests for  TestDeleteSeries_SeriesNotFound
    @Test
    public void TestDeleteSeries_SeriesNotFound() {
        Series seriesApp = new Series();
        seriesApp.captureSeriesForTest("101", "Extreme Sports", "12", "10");

        boolean deleted = seriesApp.deleteSeriesForTest("999");
        assertFalse(deleted);
    }
   //Tests for TestSeriesAgeRestriction_AgeValid
    @Test
    public void TestSeriesAgeRestriction_AgeValid() {
        Series seriesApp = new Series();
        boolean valid = seriesApp.validateAge("12");
        assertTrue(valid);
    }
//Test for  TestSeriesAgeRestriction_SeriesAgeInValid
    @Test
    public void TestSeriesAgeRestriction_SeriesAgeInValid() {
        Series seriesApp = new Series();
        boolean valid = seriesApp.validateAge("32");
        assertFalse(valid);

        boolean validText = seriesApp.validateAge("Ten");
        assertFalse(validText);
    }
}
   


