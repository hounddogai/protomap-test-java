package com.acme.finance.closeops.journal.quota;

import java.util.List;

/** A rule a journal agreement must pass. Check returns its problems, or none. */
public interface JournalAgreementRule {
    List<String> check(JournalAgreement item);
}
