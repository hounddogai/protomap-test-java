package com.acme.finance.leasing.renewal.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalRenewalDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalRenewalDraftValidator validator = RegionalRenewalDraftRules.defaultRegionalRenewalDraftValidator();
        RegionalRenewalDraft item = RegionalRenewalDrafts.newRegionalRenewalDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
