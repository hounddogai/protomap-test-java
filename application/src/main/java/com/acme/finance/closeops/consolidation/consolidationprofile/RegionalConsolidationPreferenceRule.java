package com.acme.finance.closeops.consolidation.consolidationprofile;

import java.util.List;

/** A rule a regional consolidation preference must pass. Check returns its problems, or none. */
public interface RegionalConsolidationPreferenceRule {
    List<String> check(RegionalConsolidationPreference item);
}
