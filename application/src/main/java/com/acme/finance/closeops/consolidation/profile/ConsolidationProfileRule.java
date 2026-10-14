package com.acme.finance.closeops.consolidation.profile;

import java.util.List;

/** A rule a consolidation profile must pass. Check returns its problems, or none. */
public interface ConsolidationProfileRule {
    List<String> check(ConsolidationProfile item);
}
