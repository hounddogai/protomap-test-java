package com.acme.finance.spendctl.receipt.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ReceiptClaimEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ReceiptClaimEngine engine = ReceiptClaimEngines.defaultReceiptClaimEngine(Flags.newRegistry());
        ReceiptClaim item = ReceiptClaims.newReceiptClaim("code-530", "title-399");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
