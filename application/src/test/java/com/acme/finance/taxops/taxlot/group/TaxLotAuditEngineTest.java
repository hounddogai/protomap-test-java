package com.acme.finance.taxops.taxlot.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TaxLotAuditEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TaxLotAuditEngine engine = TaxLotAuditEngines.defaultTaxLotAuditEngine(Flags.newRegistry());
        TaxLotAudit item = TaxLotAudits.newTaxLotAudit("code-367", "name-557");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
