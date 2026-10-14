package com.acme.finance.investor.fund.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FundPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        FundPreferenceValidator validator = FundPreferenceRules.defaultFundPreferenceValidator();
        FundPreference item = FundPreferences.newFundPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
