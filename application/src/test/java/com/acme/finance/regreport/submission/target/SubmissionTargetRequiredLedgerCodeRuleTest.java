package com.acme.finance.regreport.submission.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionTargetRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        SubmissionTargetRequiredLedgerCodeRule rule = new SubmissionTargetRequiredLedgerCodeRule("submission target needs a value");
        SubmissionTarget item = SubmissionTargets.newSubmissionTarget("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
