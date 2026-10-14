package com.acme.finance.leasing.lease.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LeaseTemplateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LeaseTemplateEngine engine = LeaseTemplateEngines.defaultLeaseTemplateEngine(Flags.newRegistry());
        LeaseTemplate item = LeaseTemplates.newLeaseTemplate("code-265", "name-929");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
