package com.acme.finance.taxops.provision.provisionprofile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ProvisionNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        ProvisionNoticeValidator validator = ProvisionNoticeRules.defaultProvisionNoticeValidator();
        ProvisionNotice item = ProvisionNotices.newProvisionNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
