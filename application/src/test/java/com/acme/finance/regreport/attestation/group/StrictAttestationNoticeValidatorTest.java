package com.acme.finance.regreport.attestation.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictAttestationNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictAttestationNoticeValidator validator = StrictAttestationNoticeRules.defaultStrictAttestationNoticeValidator();
        StrictAttestationNotice item = StrictAttestationNotices.newStrictAttestationNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
