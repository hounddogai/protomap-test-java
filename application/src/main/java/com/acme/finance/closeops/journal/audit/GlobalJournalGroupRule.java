package com.acme.finance.closeops.journal.audit;

import java.util.List;

/** A rule a global journal group must pass. Check returns its problems, or none. */
public interface GlobalJournalGroupRule {
    List<String> check(GlobalJournalGroup item);
}
