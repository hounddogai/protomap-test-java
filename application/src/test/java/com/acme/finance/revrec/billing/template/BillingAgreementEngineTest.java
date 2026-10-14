package com.acme.finance.revrec.billing.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BillingAgreementEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BillingAgreementEngine engine = BillingAgreementEngines.defaultBillingAgreementEngine(Flags.newRegistry());
        BillingAgreement item = BillingAgreements.newBillingAgreement("code-48", "name-363");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
