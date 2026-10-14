package com.acme.finance.fpna.variance.manifest;

import com.acme.finance.fpna.planversion.threshold.PlanVersionNotice;
import com.acme.finance.fpna.planversion.threshold.PlanVersionNoticePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualVarianceManifestFromNoticeBridge {
    private ManualVarianceManifestFromNoticeBridge() {}

    public static Map<String, Double> summarizePlanVersionNoticesForManifest(List<PlanVersionNotice> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PlanVersionNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<ManualVarianceManifest> deriveManualVarianceManifestsFromNotice(List<PlanVersionNotice> items) {
        List<ManualVarianceManifest> out = new ArrayList<>();
        for (PlanVersionNotice item : items) {
            ManualVarianceManifest derived = ManualVarianceManifests.newManualVarianceManifest(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String classifyManualVarianceManifestExtra(ManualVarianceManifest item) {
        return PlanVersionNoticePolicies.normalizePlanVersionNoticeCode(item.getCode());
    }
}
