package com.acme.finance.investor.commitment.draft;

import java.util.List;

/** A rule a commitment draft must pass. Check returns its problems, or none. */
public interface CommitmentDraftRule {
    List<String> check(CommitmentDraft item);
}
