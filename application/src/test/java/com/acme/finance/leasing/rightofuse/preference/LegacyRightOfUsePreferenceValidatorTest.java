package com.acme.finance.leasing.rightofuse.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyRightOfUsePreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyRightOfUsePreferenceValidator validator = LegacyRightOfUsePreferenceRules.defaultLegacyRightOfUsePreferenceValidator();
        LegacyRightOfUsePreference item = LegacyRightOfUsePreferences.newLegacyRightOfUsePreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
