package com.acme.finance.spendctl.purchasecard.bundle;

import com.acme.finance.spendctl.spendlimit.window.SpendLimitForecast;
import com.acme.finance.spendctl.spendlimit.window.SpendLimitProposalPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PurchaseCardCheckpointFromForecastBridge {
    private PurchaseCardCheckpointFromForecastBridge() {}

    public static Map<String, Double> summarizeSpendLimitForecastsForCheckpoint(List<SpendLimitForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SpendLimitForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<PurchaseCardCheckpoint> derivePurchaseCardCheckpointsFromForecast(List<SpendLimitForecast> items) {
        List<PurchaseCardCheckpoint> out = new ArrayList<>();
        for (SpendLimitForecast item : items) {
            PurchaseCardCheckpoint derived = PurchaseCardCheckpoints.newPurchaseCardCheckpoint(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String scorePurchaseCardCheckpoint(PurchaseCardCheckpoint item) {
        return SpendLimitProposalPolicies.normalizeSpendLimitProposalCode(item.getCode());
    }
}
