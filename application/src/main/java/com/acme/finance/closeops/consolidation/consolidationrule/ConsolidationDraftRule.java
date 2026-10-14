package com.acme.finance.closeops.consolidation.consolidationrule;

import java.util.List;

/** A rule a consolidation draft must pass. Check returns its problems, or none. */
public interface ConsolidationDraftRule {
    List<String> check(ConsolidationDraft item);
}
