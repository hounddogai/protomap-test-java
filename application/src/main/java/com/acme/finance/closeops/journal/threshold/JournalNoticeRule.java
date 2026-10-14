package com.acme.finance.closeops.journal.threshold;

import java.util.List;

/** A rule a journal notice must pass. Check returns its problems, or none. */
public interface JournalNoticeRule {
    List<String> check(JournalNotice item);
}
