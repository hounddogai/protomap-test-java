package com.acme.finance.closeops.journal.forecast;

import java.util.List;

/** A rule a journal proposal must pass. Check returns its problems, or none. */
public interface JournalProposalRule {
    List<String> check(JournalProposal item);
}
