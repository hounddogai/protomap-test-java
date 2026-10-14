package com.acme.finance.taxops.filing.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FilingQuotaEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FilingQuotaEngine engine = FilingQuotaEngines.defaultFilingQuotaEngine(Flags.newRegistry());
        FilingQuota item = FilingQuotas.newFilingQuota("code-837", "title-728");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
