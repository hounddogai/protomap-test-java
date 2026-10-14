package com.acme.finance.regreport.validation.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ValidationEntryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ValidationEntryEngine engine = ValidationEntryEngines.defaultValidationEntryEngine(Flags.newRegistry());
        ValidationEntry item = ValidationEntries.newValidationEntry("code-398", "label-224");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
