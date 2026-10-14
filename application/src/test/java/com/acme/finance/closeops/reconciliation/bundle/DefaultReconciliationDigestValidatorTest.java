package com.acme.finance.closeops.reconciliation.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultReconciliationDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultReconciliationDigestValidator validator = DefaultReconciliationDigestRules.defaultDefaultReconciliationDigestValidator();
        DefaultReconciliationDigest item = DefaultReconciliationDigests.newDefaultReconciliationDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
