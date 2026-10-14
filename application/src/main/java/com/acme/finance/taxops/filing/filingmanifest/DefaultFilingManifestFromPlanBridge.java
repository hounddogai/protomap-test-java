package com.acme.finance.taxops.filing.filingmanifest;

import com.acme.finance.taxops.withholding.adjustment.LenientWithholdingPlan;
import com.acme.finance.taxops.withholding.adjustment.StrictWithholdingAdjustmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DefaultFilingManifestFromPlanBridge {
    private DefaultFilingManifestFromPlanBridge() {}

    public static Map<String, Double> summarizeLenientWithholdingPlansForManifest(List<LenientWithholdingPlan> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LenientWithholdingPlan item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<DefaultFilingManifest> deriveDefaultFilingManifestsFromPlan(List<LenientWithholdingPlan> items) {
        List<DefaultFilingManifest> out = new ArrayList<>();
        for (LenientWithholdingPlan item : items) {
            DefaultFilingManifest derived = DefaultFilingManifests.newDefaultFilingManifest(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String projectDefaultFilingManifest(DefaultFilingManifest item) {
        return StrictWithholdingAdjustmentPolicies.normalizeStrictWithholdingAdjustmentCode(item.getCode());
    }
}
