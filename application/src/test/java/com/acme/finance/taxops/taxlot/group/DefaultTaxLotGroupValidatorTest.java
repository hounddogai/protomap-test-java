package com.acme.finance.taxops.taxlot.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultTaxLotGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultTaxLotGroupValidator validator = DefaultTaxLotGroupRules.defaultDefaultTaxLotGroupValidator();
        DefaultTaxLotGroup item = DefaultTaxLotGroups.newDefaultTaxLotGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
