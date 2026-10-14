package com.acme.finance.spendctl.vendorspend.adjustment;

import com.acme.finance.spendctl.policybreach.ledger.PolicyBreachMetric;
import com.acme.finance.spendctl.policybreach.ledger.PolicyBreachMetricPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class VendorSpendManifestFromMetricBridge {
    private VendorSpendManifestFromMetricBridge() {}

    public static Map<String, Double> summarizePolicyBreachMetricsForManifest(List<PolicyBreachMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PolicyBreachMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<VendorSpendManifest> deriveVendorSpendManifestsFromMetric(List<PolicyBreachMetric> items) {
        List<VendorSpendManifest> out = new ArrayList<>();
        for (PolicyBreachMetric item : items) {
            VendorSpendManifest derived = VendorSpendManifests.newVendorSpendManifest(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String allocateVendorSpendManifest(VendorSpendManifest item) {
        return PolicyBreachMetricPolicies.normalizePolicyBreachMetricCode(item.getCode());
    }
}
