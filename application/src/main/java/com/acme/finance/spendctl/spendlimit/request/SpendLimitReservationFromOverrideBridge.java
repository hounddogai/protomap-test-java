package com.acme.finance.spendctl.spendlimit.request;

import com.acme.finance.spendctl.spendlimit.agreement.SpendLimitOverride;
import com.acme.finance.spendctl.spendlimit.agreement.SpendLimitOverridePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SpendLimitReservationFromOverrideBridge {
    private SpendLimitReservationFromOverrideBridge() {}

    public static Map<String, Double> summarizeSpendLimitOverridesForReservation(List<SpendLimitOverride> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SpendLimitOverride item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<SpendLimitReservation> deriveSpendLimitReservationsFromOverride(List<SpendLimitOverride> items) {
        List<SpendLimitReservation> out = new ArrayList<>();
        for (SpendLimitOverride item : items) {
            SpendLimitReservation derived = SpendLimitReservations.newSpendLimitReservation(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String deriveSpendLimitReservation(SpendLimitReservation item) {
        return SpendLimitOverridePolicies.normalizeSpendLimitOverrideCode(item.getCode());
    }
}
