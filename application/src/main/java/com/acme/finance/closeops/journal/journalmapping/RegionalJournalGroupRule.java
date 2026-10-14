package com.acme.finance.closeops.journal.journalmapping;

import java.util.List;

/** A rule a regional journal group must pass. Check returns its problems, or none. */
public interface RegionalJournalGroupRule {
    List<String> check(RegionalJournalGroup item);
}
