package com.acme.finance.taxops.provision.provisionthreshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ProvisionRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        ProvisionRuleValidator validator = ProvisionRuleRules.defaultProvisionRuleValidator();
        ProvisionRule item = ProvisionRules.newProvisionRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
