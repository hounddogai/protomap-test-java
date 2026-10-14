package com.acme.finance.taxops.provision.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ProvisionMappingEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ProvisionMappingEngine engine = ProvisionMappingEngines.defaultProvisionMappingEngine(Flags.newRegistry());
        ProvisionMapping item = ProvisionMappings.newProvisionMapping("code-591", "name-247");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
