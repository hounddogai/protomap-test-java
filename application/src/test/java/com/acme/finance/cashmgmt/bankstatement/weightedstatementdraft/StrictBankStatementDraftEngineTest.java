package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StrictBankStatementDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictBankStatementDraftEngine engine = StrictBankStatementDraftEngines.defaultStrictBankStatementDraftEngine(Flags.newRegistry());
        StrictBankStatementDraft item = StrictBankStatementDrafts.newStrictBankStatementDraft("code-335", "name-728");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
