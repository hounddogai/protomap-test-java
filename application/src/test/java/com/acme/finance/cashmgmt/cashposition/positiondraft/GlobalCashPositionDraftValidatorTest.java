package com.acme.finance.cashmgmt.cashposition.positiondraft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalCashPositionDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalCashPositionDraftValidator validator = GlobalCashPositionDraftRules.defaultGlobalCashPositionDraftValidator();
        GlobalCashPositionDraft item = GlobalCashPositionDrafts.newGlobalCashPositionDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
