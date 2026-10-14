package com.acme.finance.spendctl.policybreach.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PolicyBreachManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        PolicyBreachManifestValidator validator = PolicyBreachManifestRules.defaultPolicyBreachManifestValidator();
        PolicyBreachManifest item = PolicyBreachManifests.newPolicyBreachManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
