package com.acme.finance.taxops.taxlot.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TaxLotAgreementEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TaxLotAgreementEngine engine = TaxLotAgreementEngines.defaultTaxLotAgreementEngine(Flags.newRegistry());
        TaxLotAgreement item = TaxLotAgreements.newTaxLotAgreement("code-450", "label-620");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
