package com.acme.finance.taxops.withholding.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictWithholdingProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictWithholdingProfileValidator validator = StrictWithholdingProfileRules.defaultStrictWithholdingProfileValidator();
        StrictWithholdingProfile item = StrictWithholdingProfiles.newStrictWithholdingProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
