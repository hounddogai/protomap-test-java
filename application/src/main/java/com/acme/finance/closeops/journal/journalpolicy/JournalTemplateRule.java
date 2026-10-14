package com.acme.finance.closeops.journal.journalpolicy;

import java.util.List;

/** A rule a journal template must pass. Check returns its problems, or none. */
public interface JournalTemplateRule {
    List<String> check(JournalTemplate item);
}
