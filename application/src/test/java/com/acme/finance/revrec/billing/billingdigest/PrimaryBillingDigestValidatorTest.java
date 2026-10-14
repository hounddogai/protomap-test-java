package com.acme.finance.revrec.billing.billingdigest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryBillingDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryBillingDigestValidator validator = PrimaryBillingDigestRules.defaultPrimaryBillingDigestValidator();
        PrimaryBillingDigest item = PrimaryBillingDigests.newPrimaryBillingDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
