package com.acme.finance.closeops.consolidation.review;

import java.util.List;

/** A rule a pending consolidation draft must pass. Check returns its problems, or none. */
public interface PendingConsolidationDraftRule {
    List<String> check(PendingConsolidationDraft item);
}
