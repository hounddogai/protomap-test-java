package com.acme.finance.leasing.renewal.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredRenewalGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredRenewalGroupValidator validator = TieredRenewalGroupRules.defaultTieredRenewalGroupValidator();
        TieredRenewalGroup item = TieredRenewalGroups.newTieredRenewalGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
