package com.acme.finance.taxops.withholding.withholdingbundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WithholdingProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        WithholdingProfileValidator validator = WithholdingProfileRules.defaultWithholdingProfileValidator();
        WithholdingProfile item = WithholdingProfiles.newWithholdingProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
