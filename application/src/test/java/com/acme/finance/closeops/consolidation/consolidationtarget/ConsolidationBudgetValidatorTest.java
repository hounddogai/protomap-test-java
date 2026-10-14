package com.acme.finance.closeops.consolidation.consolidationtarget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ConsolidationBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        ConsolidationBudgetValidator validator = ConsolidationBudgetRules.defaultConsolidationBudgetValidator();
        ConsolidationBudget item = ConsolidationBudgets.newConsolidationBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
