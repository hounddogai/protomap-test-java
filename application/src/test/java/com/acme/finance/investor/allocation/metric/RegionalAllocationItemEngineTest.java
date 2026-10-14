package com.acme.finance.investor.allocation.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalAllocationItemEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalAllocationItemEngine engine = RegionalAllocationItemEngines.defaultRegionalAllocationItemEngine();
        RegionalAllocationItem item = RegionalAllocationItems.newRegionalAllocationItem("code-80", "name-537");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
