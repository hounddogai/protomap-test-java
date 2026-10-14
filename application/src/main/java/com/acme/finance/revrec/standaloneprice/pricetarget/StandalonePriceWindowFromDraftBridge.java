package com.acme.finance.revrec.standaloneprice.pricetarget;

import com.acme.finance.revrec.billing.billingsegment.PrimaryBillingDraft;
import com.acme.finance.revrec.billing.billingsegment.WeightedBillingSegmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StandalonePriceWindowFromDraftBridge {
    private StandalonePriceWindowFromDraftBridge() {}

    public static Map<String, Double> summarizePrimaryBillingDraftsForWindow(List<PrimaryBillingDraft> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PrimaryBillingDraft item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<StandalonePriceWindow> deriveStandalonePriceWindowsFromDraft(List<PrimaryBillingDraft> items) {
        List<StandalonePriceWindow> out = new ArrayList<>();
        for (PrimaryBillingDraft item : items) {
            StandalonePriceWindow derived = StandalonePriceWindows.newStandalonePriceWindow(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String deriveStandalonePriceWindow(StandalonePriceWindow item) {
        return WeightedBillingSegmentPolicies.normalizeWeightedBillingSegmentCode(item.getCode());
    }
}
