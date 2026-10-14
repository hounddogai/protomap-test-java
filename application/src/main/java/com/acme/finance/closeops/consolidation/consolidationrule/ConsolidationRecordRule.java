package com.acme.finance.closeops.consolidation.consolidationrule;

import java.util.List;

/** A rule a consolidation record must pass. Check returns its problems, or none. */
public interface ConsolidationRecordRule {
    List<String> check(ConsolidationRecord item);
}
