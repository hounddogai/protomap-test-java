package com.acme.finance.closeops.consolidation.consolidationtarget;

import java.util.List;

/** A rule a strict consolidation target must pass. Check returns its problems, or none. */
public interface StrictConsolidationTargetRule {
    List<String> check(StrictConsolidationTarget item);
}
