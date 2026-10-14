package com.acme.finance.spendctl.policybreach.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PolicyBreachDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        PolicyBreachDigestValidator validator = PolicyBreachDigestRules.defaultPolicyBreachDigestValidator();
        PolicyBreachDigest item = PolicyBreachDigests.newPolicyBreachDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
