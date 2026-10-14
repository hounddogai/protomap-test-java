package com.acme.finance.closeops.journal.agreement;

import java.util.List;

/** A rule a journal digest must pass. Check returns its problems, or none. */
public interface JournalDigestRule {
    List<String> check(JournalDigest item);
}
