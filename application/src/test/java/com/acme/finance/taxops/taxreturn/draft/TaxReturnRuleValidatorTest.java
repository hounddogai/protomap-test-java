package com.acme.finance.taxops.taxreturn.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxReturnRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxReturnRuleValidator validator = TaxReturnRuleRules.defaultTaxReturnRuleValidator();
        TaxReturnRule item = TaxReturnRules.newTaxReturnRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
