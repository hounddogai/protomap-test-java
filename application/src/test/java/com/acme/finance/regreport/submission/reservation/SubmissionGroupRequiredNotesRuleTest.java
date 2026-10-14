package com.acme.finance.regreport.submission.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionGroupRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        SubmissionGroupRequiredNotesRule rule = new SubmissionGroupRequiredNotesRule("submission group needs this field");
        SubmissionGroup item = SubmissionGroups.newSubmissionGroup("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
