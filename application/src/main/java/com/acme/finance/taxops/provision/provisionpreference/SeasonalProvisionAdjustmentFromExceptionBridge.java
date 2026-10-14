package com.acme.finance.taxops.provision.provisionpreference;

import com.acme.finance.taxops.provision.exception.RegionalProvisionException;
import com.acme.finance.taxops.provision.exception.TieredProvisionProfilePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SeasonalProvisionAdjustmentFromExceptionBridge {
    private SeasonalProvisionAdjustmentFromExceptionBridge() {}

    public static Map<String, Double> summarizeRegionalProvisionExceptionsForAdjustment(List<RegionalProvisionException> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RegionalProvisionException item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<SeasonalProvisionAdjustment> deriveSeasonalProvisionAdjustmentsFromException(List<RegionalProvisionException> items) {
        List<SeasonalProvisionAdjustment> out = new ArrayList<>();
        for (RegionalProvisionException item : items) {
            SeasonalProvisionAdjustment derived = SeasonalProvisionAdjustments.newSeasonalProvisionAdjustment(
                    item.getCode() + "-plan",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double splitSeasonalProvisionAdjustment(SeasonalProvisionAdjustment item) {
        return TieredProvisionProfilePolicies.tieredProvisionProfileWeight(5, true);
    }
}
