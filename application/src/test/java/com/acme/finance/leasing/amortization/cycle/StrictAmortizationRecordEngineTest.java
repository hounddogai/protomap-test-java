package com.acme.finance.leasing.amortization.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StrictAmortizationRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictAmortizationRecordEngine engine = StrictAmortizationRecordEngines.defaultStrictAmortizationRecordEngine(Flags.newRegistry());
        StrictAmortizationRecord item = StrictAmortizationRecords.newStrictAmortizationRecord("code-922", "title-904");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
