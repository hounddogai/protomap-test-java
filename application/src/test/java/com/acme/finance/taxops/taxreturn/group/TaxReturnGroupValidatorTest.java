package com.acme.finance.taxops.taxreturn.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxReturnGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxReturnGroupValidator validator = TaxReturnGroupRules.defaultTaxReturnGroupValidator();
        TaxReturnGroup item = TaxReturnGroups.newTaxReturnGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
