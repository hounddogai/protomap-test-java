package com.acme.finance.closeops.journal.schedule;

import java.util.List;

/** A rule a adaptive journal adjustment must pass. Check returns its problems, or none. */
public interface AdaptiveJournalAdjustmentRule {
    List<String> check(AdaptiveJournalAdjustment item);
}
