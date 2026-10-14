package com.acme.finance.taxops.provision.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RegionalProvisionExceptionEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalProvisionExceptionEngine engine = RegionalProvisionExceptionEngines.defaultRegionalProvisionExceptionEngine(Flags.newRegistry());
        RegionalProvisionException item = RegionalProvisionExceptions.newRegionalProvisionException("code-946", "label-920");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
