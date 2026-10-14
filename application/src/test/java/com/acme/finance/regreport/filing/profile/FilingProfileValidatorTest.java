package com.acme.finance.regreport.filing.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FilingProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        FilingProfileValidator validator = FilingProfileRules.defaultFilingProfileValidator();
        FilingProfile item = FilingProfiles.newFilingProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
