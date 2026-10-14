package com.acme.finance.regreport.filing.window;

import com.acme.finance.regreport.validation.validationrequest.GlobalValidationRequest;
import com.acme.finance.regreport.validation.validationrequest.RegionalValidationVariancePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalFilingSnapshotFromRequestBridge {
    private GlobalFilingSnapshotFromRequestBridge() {}

    public static Map<String, Double> summarizeGlobalValidationRequestsForSnapshot(List<GlobalValidationRequest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalValidationRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalFilingSnapshot> deriveGlobalFilingSnapshotsFromRequest(List<GlobalValidationRequest> items) {
        List<GlobalFilingSnapshot> out = new ArrayList<>();
        for (GlobalValidationRequest item : items) {
            GlobalFilingSnapshot derived = GlobalFilingSnapshots.newGlobalFilingSnapshot(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String rankGlobalFilingSnapshot(GlobalFilingSnapshot item) {
        return RegionalValidationVariancePolicies.classifyRegionalValidationVariance(item.effectiveExposure());
    }
}
