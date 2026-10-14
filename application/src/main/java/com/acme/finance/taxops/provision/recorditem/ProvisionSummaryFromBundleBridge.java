package com.acme.finance.taxops.provision.recorditem;

import com.acme.finance.taxops.withholding.bundle.WithholdingBundle;
import com.acme.finance.taxops.withholding.bundle.WithholdingRequestPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ProvisionSummaryFromBundleBridge {
    private ProvisionSummaryFromBundleBridge() {}

    public static Map<String, Double> summarizeWithholdingBundlesForSummary(List<WithholdingBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WithholdingBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ProvisionSummary> deriveProvisionSummariesFromBundle(List<WithholdingBundle> items) {
        List<ProvisionSummary> out = new ArrayList<>();
        for (WithholdingBundle item : items) {
            ProvisionSummary derived = ProvisionSummaries.newProvisionSummary(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planProvisionSummary(ProvisionSummary item) {
        return WithholdingRequestPolicies.classifyWithholdingRequest(item.adjustedVolume());
    }
}
