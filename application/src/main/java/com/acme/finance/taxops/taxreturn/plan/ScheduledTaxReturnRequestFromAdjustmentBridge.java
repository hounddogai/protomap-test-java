package com.acme.finance.taxops.taxreturn.plan;

import com.acme.finance.taxops.provision.provisionprofile.LenientProvisionBundlePolicies;
import com.acme.finance.taxops.provision.provisionprofile.ProvisionAdjustment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduledTaxReturnRequestFromAdjustmentBridge {
    private ScheduledTaxReturnRequestFromAdjustmentBridge() {}

    public static Map<String, Double> summarizeProvisionAdjustmentsForRequest(List<ProvisionAdjustment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ProvisionAdjustment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduledTaxReturnRequest> deriveScheduledTaxReturnRequestsFromAdjustment(List<ProvisionAdjustment> items) {
        List<ScheduledTaxReturnRequest> out = new ArrayList<>();
        for (ProvisionAdjustment item : items) {
            ScheduledTaxReturnRequest derived = ScheduledTaxReturnRequests.newScheduledTaxReturnRequest(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String projectScheduledTaxReturnRequest(ScheduledTaxReturnRequest item) {
        return LenientProvisionBundlePolicies.normalizeLenientProvisionBundleCode(item.getCode());
    }
}
