package com.acme.finance.closeops.journal.agreement;

import java.util.List;

/** A rule a capped journal agreement must pass. Check returns its problems, or none. */
public interface CappedJournalAgreementRule {
    List<String> check(CappedJournalAgreement item);
}
