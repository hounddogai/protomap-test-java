package com.acme.finance.taxops.filing.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FilingAgreementEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FilingAgreementEngine engine = FilingAgreementEngines.defaultFilingAgreementEngine(Flags.newRegistry());
        FilingAgreement item = FilingAgreements.newFilingAgreement("code-693", "label-217");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
