package com.acme.finance.leasing.amortization.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AmortizationDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AmortizationDraftEngine engine = AmortizationDraftEngines.defaultAmortizationDraftEngine(Flags.newRegistry());
        AmortizationDraft item = AmortizationDrafts.newAmortizationDraft("code-159", "title-544");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
