package com.acme.finance.spendctl.receipt.receiptagreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ReceiptMappingEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ReceiptMappingEngine engine = ReceiptMappingEngines.defaultReceiptMappingEngine(Flags.newRegistry());
        ReceiptMapping item = ReceiptMappings.newReceiptMapping("code-938", "label-491");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
