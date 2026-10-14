package com.acme.finance.closeops.consolidation.consolidationrule;

import java.util.List;

/** A rule a primary consolidation draft must pass. Check returns its problems, or none. */
public interface PrimaryConsolidationDraftRule {
    List<String> check(PrimaryConsolidationDraft item);
}
