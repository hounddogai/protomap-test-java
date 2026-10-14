package com.acme.finance.regreport.submission.submissionmetric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SubmissionForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SubmissionForecastEngine engine = SubmissionForecastEngines.defaultSubmissionForecastEngine(Flags.newRegistry());
        SubmissionForecast item = SubmissionForecasts.newSubmissionForecast("code-983", "label-160");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
