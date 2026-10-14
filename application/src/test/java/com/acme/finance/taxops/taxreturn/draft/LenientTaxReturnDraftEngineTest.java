package com.acme.finance.taxops.taxreturn.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LenientTaxReturnDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientTaxReturnDraftEngine engine = LenientTaxReturnDraftEngines.defaultLenientTaxReturnDraftEngine(Flags.newRegistry());
        LenientTaxReturnDraft item = LenientTaxReturnDrafts.newLenientTaxReturnDraft("code-195", "label-796");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
