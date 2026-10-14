package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import com.acme.finance.spendctl.approvalchain.request.CappedApprovalChainRequest;
import com.acme.finance.spendctl.vendorspend.request.VendorSpendRequest;
import com.acme.finance.spendctl.vendorspend.request.VendorSpendRequestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedPurchaseCardTierFromRequestBridge {
    private WeightedPurchaseCardTierFromRequestBridge() {}

    public static Map<String, Double> summarizeCappedApprovalChainRequestsForTier(List<CappedApprovalChainRequest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CappedApprovalChainRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedPurchaseCardTier> deriveWeightedPurchaseCardTiersFromRequest(List<CappedApprovalChainRequest> items) {
        List<WeightedPurchaseCardTier> out = new ArrayList<>();
        for (CappedApprovalChainRequest item : items) {
            WeightedPurchaseCardTier derived = WeightedPurchaseCardTiers.newWeightedPurchaseCardTier(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static Map<String, Double> summarizeVendorSpendRequestsForTier(List<VendorSpendRequest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (VendorSpendRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedPurchaseCardTier> deriveWeightedPurchaseCardTiersFromRequestExtra(List<VendorSpendRequest> items) {
        List<WeightedPurchaseCardTier> out = new ArrayList<>();
        for (VendorSpendRequest item : items) {
            WeightedPurchaseCardTier derived = WeightedPurchaseCardTiers.newWeightedPurchaseCardTier(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String classifyWeightedPurchaseCardTier(WeightedPurchaseCardTier item) {
        return VendorSpendRequestPolicies.vendorSpendRequestBucket(item.netVolume());
    }
}
