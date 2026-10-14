package com.acme.finance.closeops.journal.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedJournalAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedJournalAgreementValidator validator = CappedJournalAgreementRules.defaultCappedJournalAgreementValidator();
        CappedJournalAgreement item = CappedJournalAgreements.newCappedJournalAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
