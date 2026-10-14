package com.acme.finance.closeops.journal.journalmapping;

import java.util.List;

/** A rule a journal group must pass. Check returns its problems, or none. */
public interface JournalGroupRule {
    List<String> check(JournalGroup item);
}
