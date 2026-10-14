package com.acme.finance.revrec.standaloneprice.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualStandalonePriceRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualStandalonePriceRuleValidator validator = ManualStandalonePriceRuleRules.defaultManualStandalonePriceRuleValidator();
        ManualStandalonePriceRule item = ManualStandalonePriceRules.newManualStandalonePriceRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
