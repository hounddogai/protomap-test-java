package com.acme.finance.closeops.consolidation.metric;

import java.util.List;

/** A rule a capped consolidation record must pass. Check returns its problems, or none. */
public interface CappedConsolidationRecordRule {
    List<String> check(CappedConsolidationRecord item);
}
