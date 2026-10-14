package com.acme.finance.taxops.provision.digest;

import com.acme.finance.taxops.withholding.reservation.SeasonalWithholdingMilestone;
import com.acme.finance.taxops.withholding.reservation.WithholdingReservationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ProvisionBudgetFromMilestoneBridge {
    private ProvisionBudgetFromMilestoneBridge() {}

    public static Map<String, Double> summarizeSeasonalWithholdingMilestonesForBudget(List<SeasonalWithholdingMilestone> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SeasonalWithholdingMilestone item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ProvisionBudget> deriveProvisionBudgetsFromMilestone(List<SeasonalWithholdingMilestone> items) {
        List<ProvisionBudget> out = new ArrayList<>();
        for (SeasonalWithholdingMilestone item : items) {
            ProvisionBudget derived = ProvisionBudgets.newProvisionBudget(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyProvisionBudget(ProvisionBudget item) {
        return WithholdingReservationPolicies.classifyWithholdingReservation(item.adjustedExposure());
    }
}
