package com.acme.finance.closeops.journal.journalpolicy;

import java.util.List;

/** A rule a journal manifest must pass. Check returns its problems, or none. */
public interface JournalManifestRule {
    List<String> check(JournalManifest item);
}
