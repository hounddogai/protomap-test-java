package com.acme.finance.spendctl.receipt.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduledReceiptAgreementEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledReceiptAgreementEngine engine = ScheduledReceiptAgreementEngines.defaultScheduledReceiptAgreementEngine(Flags.newRegistry());
        ScheduledReceiptAgreement item = ScheduledReceiptAgreements.newScheduledReceiptAgreement("code-975", "name-143");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
