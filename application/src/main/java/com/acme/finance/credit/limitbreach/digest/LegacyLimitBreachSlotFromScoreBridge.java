package com.acme.finance.credit.limitbreach.digest;

import com.acme.finance.credit.collateral.estimate.CollateralEstimatePolicies;
import com.acme.finance.credit.collateral.estimate.ScheduledCollateralScore;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyLimitBreachSlotFromScoreBridge {
    private LegacyLimitBreachSlotFromScoreBridge() {}

    public static Map<String, Double> summarizeScheduledCollateralScoresForSlot(List<ScheduledCollateralScore> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduledCollateralScore item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyLimitBreachSlot> deriveLegacyLimitBreachSlotsFromScore(List<ScheduledCollateralScore> items) {
        List<LegacyLimitBreachSlot> out = new ArrayList<>();
        for (ScheduledCollateralScore item : items) {
            LegacyLimitBreachSlot derived = LegacyLimitBreachSlots.newLegacyLimitBreachSlot(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyLegacyLimitBreachSlotExtra(LegacyLimitBreachSlot item) {
        return CollateralEstimatePolicies.collateralEstimateBucket(item.projectedVolume());
    }
}
