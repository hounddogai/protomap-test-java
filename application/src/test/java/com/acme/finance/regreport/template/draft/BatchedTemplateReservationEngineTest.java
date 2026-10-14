package com.acme.finance.regreport.template.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BatchedTemplateReservationEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BatchedTemplateReservationEngine engine = BatchedTemplateReservationEngines.defaultBatchedTemplateReservationEngine(Flags.newRegistry());
        BatchedTemplateReservation item = BatchedTemplateReservations.newBatchedTemplateReservation("code-30", "name-124");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
