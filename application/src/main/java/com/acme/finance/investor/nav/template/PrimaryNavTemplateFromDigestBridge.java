package com.acme.finance.investor.nav.template;

import com.acme.finance.investor.allocation.adjustment.AllocationAdjustmentPolicies;
import com.acme.finance.investor.allocation.adjustment.AllocationDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PrimaryNavTemplateFromDigestBridge {
    private PrimaryNavTemplateFromDigestBridge() {}

    public static Map<String, Double> summarizeAllocationDigestsForTemplate(List<AllocationDigest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AllocationDigest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<PrimaryNavTemplate> derivePrimaryNavTemplatesFromDigest(List<AllocationDigest> items) {
        List<PrimaryNavTemplate> out = new ArrayList<>();
        for (AllocationDigest item : items) {
            PrimaryNavTemplate derived = PrimaryNavTemplates.newPrimaryNavTemplate(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String projectPrimaryNavTemplate(PrimaryNavTemplate item) {
        return AllocationAdjustmentPolicies.normalizeAllocationAdjustmentCode(item.getCode());
    }
}
