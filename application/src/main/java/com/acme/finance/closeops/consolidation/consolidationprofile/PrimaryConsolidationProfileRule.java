package com.acme.finance.closeops.consolidation.consolidationprofile;

import java.util.List;

/** A rule a primary consolidation profile must pass. Check returns its problems, or none. */
public interface PrimaryConsolidationProfileRule {
    List<String> check(PrimaryConsolidationProfile item);
}
