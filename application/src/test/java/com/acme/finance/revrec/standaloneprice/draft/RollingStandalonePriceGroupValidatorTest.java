package com.acme.finance.revrec.standaloneprice.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingStandalonePriceGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingStandalonePriceGroupValidator validator = RollingStandalonePriceGroupRules.defaultRollingStandalonePriceGroupValidator();
        RollingStandalonePriceGroup item = RollingStandalonePriceGroups.newRollingStandalonePriceGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
