package com.acme.finance.taxops.withholding.schedule;

import com.acme.finance.taxops.provision.metric.ProvisionPlanPolicies;
import com.acme.finance.taxops.provision.metric.ProvisionQuota;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingWithholdingBaselineFromQuotaBridge {
    private PendingWithholdingBaselineFromQuotaBridge() {}

    public static Map<String, Double> summarizeProvisionQuotasForBaseline(List<ProvisionQuota> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ProvisionQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<PendingWithholdingBaseline> derivePendingWithholdingBaselinesFromQuota(List<ProvisionQuota> items) {
        List<PendingWithholdingBaseline> out = new ArrayList<>();
        for (ProvisionQuota item : items) {
            PendingWithholdingBaseline derived = PendingWithholdingBaselines.newPendingWithholdingBaseline(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double assignPendingWithholdingBaseline(PendingWithholdingBaseline item) {
        return ProvisionPlanPolicies.provisionPlanWeight(5, true);
    }
}
