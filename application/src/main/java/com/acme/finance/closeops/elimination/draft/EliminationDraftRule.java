package com.acme.finance.closeops.elimination.draft;

import java.util.List;

/** A rule a elimination draft must pass. Check returns its problems, or none. */
public interface EliminationDraftRule {
    List<String> check(EliminationDraft item);
}
