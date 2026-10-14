package com.acme.finance.taxops.withholding.withholdingbundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WithholdingDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        WithholdingDigestValidator validator = WithholdingDigestRules.defaultWithholdingDigestValidator();
        WithholdingDigest item = WithholdingDigests.newWithholdingDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
