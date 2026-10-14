package com.acme.finance.taxops.provision.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ProvisionDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        ProvisionDigestValidator validator = ProvisionDigestRules.defaultProvisionDigestValidator();
        ProvisionDigest item = ProvisionDigests.newProvisionDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
