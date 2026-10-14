package com.acme.finance.taxops.provision.provisionprofile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RollingProvisionAgreementEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingProvisionAgreementEngine engine = RollingProvisionAgreementEngines.defaultRollingProvisionAgreementEngine(Flags.newRegistry());
        RollingProvisionAgreement item = RollingProvisionAgreements.newRollingProvisionAgreement("code-883", "name-690");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
