package com.acme.finance.spendctl.spendlimit.profile;

import com.acme.finance.spendctl.vendorspend.adjustment.VendorSpendAdjustmentPolicies;
import com.acme.finance.spendctl.vendorspend.adjustment.VendorSpendManifest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SpendLimitRequestFromManifestBridge {
    private SpendLimitRequestFromManifestBridge() {}

    public static Map<String, Double> summarizeVendorSpendManifestsForRequest(List<VendorSpendManifest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (VendorSpendManifest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<SpendLimitRequest> deriveSpendLimitRequestsFromManifest(List<VendorSpendManifest> items) {
        List<SpendLimitRequest> out = new ArrayList<>();
        for (VendorSpendManifest item : items) {
            SpendLimitRequest derived = SpendLimitRequests.newSpendLimitRequest(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double normalizeSpendLimitRequest(SpendLimitRequest item) {
        return VendorSpendAdjustmentPolicies.vendorSpendAdjustmentWeight(2, true);
    }
}
