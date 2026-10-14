package com.acme.finance.closeops.consolidation.snapshot;

import java.util.List;

/** A rule a global consolidation draft must pass. Check returns its problems, or none. */
public interface GlobalConsolidationDraftRule {
    List<String> check(GlobalConsolidationDraft item);
}
