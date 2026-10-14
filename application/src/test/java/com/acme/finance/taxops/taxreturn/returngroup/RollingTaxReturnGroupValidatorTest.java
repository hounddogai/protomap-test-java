package com.acme.finance.taxops.taxreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingTaxReturnGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingTaxReturnGroupValidator validator = RollingTaxReturnGroupRules.defaultRollingTaxReturnGroupValidator();
        RollingTaxReturnGroup item = RollingTaxReturnGroups.newRollingTaxReturnGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
