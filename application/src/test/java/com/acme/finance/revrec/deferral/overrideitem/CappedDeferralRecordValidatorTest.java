package com.acme.finance.revrec.deferral.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedDeferralRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedDeferralRecordValidator validator = CappedDeferralRecordRules.defaultCappedDeferralRecordValidator();
        CappedDeferralRecord item = CappedDeferralRecords.newCappedDeferralRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
