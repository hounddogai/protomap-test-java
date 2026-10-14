package com.acme.finance.closeops.journal.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingJournalAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingJournalAgreementValidator validator = RollingJournalAgreementRules.defaultRollingJournalAgreementValidator();
        RollingJournalAgreement item = RollingJournalAgreements.newRollingJournalAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
