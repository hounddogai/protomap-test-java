package com.acme.finance.closeops.journal.tier;

import java.util.List;

/** A rule a rolling journal agreement must pass. Check returns its problems, or none. */
public interface RollingJournalAgreementRule {
    List<String> check(RollingJournalAgreement item);
}
