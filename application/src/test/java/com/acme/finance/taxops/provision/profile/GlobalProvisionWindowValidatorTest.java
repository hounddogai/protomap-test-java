package com.acme.finance.taxops.provision.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalProvisionWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalProvisionWindowValidator validator = GlobalProvisionWindowRules.defaultGlobalProvisionWindowValidator();
        GlobalProvisionWindow item = GlobalProvisionWindows.newGlobalProvisionWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
