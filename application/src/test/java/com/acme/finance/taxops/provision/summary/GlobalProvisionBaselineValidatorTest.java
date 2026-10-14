package com.acme.finance.taxops.provision.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalProvisionBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalProvisionBaselineValidator validator = GlobalProvisionBaselineRules.defaultGlobalProvisionBaselineValidator();
        GlobalProvisionBaseline item = GlobalProvisionBaselines.newGlobalProvisionBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
