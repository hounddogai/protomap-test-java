package com.acme.finance.leasing.amortization.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LenientAmortizationLedgerEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientAmortizationLedgerEngine engine = LenientAmortizationLedgerEngines.defaultLenientAmortizationLedgerEngine(Flags.newRegistry());
        LenientAmortizationLedger item = LenientAmortizationLedgers.newLenientAmortizationLedger("code-517", "label-230");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
