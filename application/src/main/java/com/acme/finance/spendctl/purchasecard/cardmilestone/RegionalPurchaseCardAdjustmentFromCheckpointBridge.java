package com.acme.finance.spendctl.purchasecard.cardmilestone;

import com.acme.finance.spendctl.purchasecard.milestone.PurchaseCardAgreementPolicies;
import com.acme.finance.spendctl.purchasecard.milestone.SeasonalPurchaseCardCheckpoint;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalPurchaseCardAdjustmentFromCheckpointBridge {
    private RegionalPurchaseCardAdjustmentFromCheckpointBridge() {}

    public static Map<String, Double> summarizeSeasonalPurchaseCardCheckpointsForAdjustment(List<SeasonalPurchaseCardCheckpoint> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SeasonalPurchaseCardCheckpoint item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalPurchaseCardAdjustment> deriveRegionalPurchaseCardAdjustmentsFromCheckpoint(List<SeasonalPurchaseCardCheckpoint> items) {
        List<RegionalPurchaseCardAdjustment> out = new ArrayList<>();
        for (SeasonalPurchaseCardCheckpoint item : items) {
            RegionalPurchaseCardAdjustment derived = RegionalPurchaseCardAdjustments.newRegionalPurchaseCardAdjustment(
                    item.getCode() + "-copy",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String rankRegionalPurchaseCardAdjustment(RegionalPurchaseCardAdjustment item) {
        return PurchaseCardAgreementPolicies.purchaseCardAgreementBucket(item.projectedVolume());
    }
}
