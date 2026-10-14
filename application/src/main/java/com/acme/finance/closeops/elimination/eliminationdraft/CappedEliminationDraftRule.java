package com.acme.finance.closeops.elimination.eliminationdraft;

import java.util.List;

/** A rule a capped elimination draft must pass. Check returns its problems, or none. */
public interface CappedEliminationDraftRule {
    List<String> check(CappedEliminationDraft item);
}
