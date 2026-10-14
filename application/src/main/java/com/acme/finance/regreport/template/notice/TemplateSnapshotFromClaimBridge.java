package com.acme.finance.regreport.template.notice;

import com.acme.finance.regreport.validation.rollup.GlobalValidationClaim;
import com.acme.finance.regreport.validation.rollup.ValidationThresholdPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TemplateSnapshotFromClaimBridge {
    private TemplateSnapshotFromClaimBridge() {}

    public static Map<String, Double> summarizeGlobalValidationClaimsForSnapshot(List<GlobalValidationClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalValidationClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<TemplateSnapshot> deriveTemplateSnapshotsFromClaim(List<GlobalValidationClaim> items) {
        List<TemplateSnapshot> out = new ArrayList<>();
        for (GlobalValidationClaim item : items) {
            TemplateSnapshot derived = TemplateSnapshots.newTemplateSnapshot(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String applyTemplateSnapshot(TemplateSnapshot item) {
        return ValidationThresholdPolicies.validationThresholdBucket(item.netExposure());
    }
}
