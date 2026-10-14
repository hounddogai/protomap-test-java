package com.acme.finance.leasing.amortization.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AmortizationAuditEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AmortizationAuditEngine engine = AmortizationAuditEngines.defaultAmortizationAuditEngine(Flags.newRegistry());
        AmortizationAudit item = AmortizationAudits.newAmortizationAudit("code-814", "title-53");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
