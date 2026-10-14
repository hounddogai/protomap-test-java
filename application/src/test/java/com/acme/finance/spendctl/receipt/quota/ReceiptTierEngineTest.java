package com.acme.finance.spendctl.receipt.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ReceiptTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ReceiptTierEngine engine = ReceiptTierEngines.defaultReceiptTierEngine(Flags.newRegistry());
        ReceiptTier item = ReceiptTiers.newReceiptTier("code-419", "label-881");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
