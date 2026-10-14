package com.acme.finance.closeops.elimination.draft;

import java.util.List;

/** A rule a elimination record must pass. Check returns its problems, or none. */
public interface EliminationRecordRule {
    List<String> check(EliminationRecord item);
}
