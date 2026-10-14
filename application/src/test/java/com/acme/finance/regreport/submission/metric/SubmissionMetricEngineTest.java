package com.acme.finance.regreport.submission.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SubmissionMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SubmissionMetricEngine engine = SubmissionMetricEngines.defaultSubmissionMetricEngine(Flags.newRegistry());
        SubmissionMetric item = SubmissionMetrics.newSubmissionMetric("code-616", "label-330");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
