package com.acme.finance.closeops.consolidation.consolidationprofile;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RegionalConsolidationPreferenceWorkflows {
    private RegionalConsolidationPreferenceWorkflows() {}

    public static RegionalConsolidationPreferenceDesk newRegionalConsolidationPreferenceDesk(RegionalConsolidationPreferenceStore store, Clock clock) {
        return new RegionalConsolidationPreferenceDesk(
                store,
                RegionalConsolidationPreferenceRules.defaultRegionalConsolidationPreferenceValidator(),
                clock,
                new ArrayList<>(),
                RegionalConsolidationPreferenceEngines.defaultRegionalConsolidationPreferenceEngine());
    }
}
