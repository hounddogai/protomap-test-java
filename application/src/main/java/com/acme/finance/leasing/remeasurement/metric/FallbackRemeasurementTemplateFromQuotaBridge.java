package com.acme.finance.leasing.remeasurement.metric;

import com.acme.finance.leasing.rightofuse.userollup.RightOfUseQuota;
import com.acme.finance.leasing.rightofuse.userollup.RightOfUseScorePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FallbackRemeasurementTemplateFromQuotaBridge {
    private FallbackRemeasurementTemplateFromQuotaBridge() {}

    public static Map<String, Double> summarizeRightOfUseQuotasForTemplate(List<RightOfUseQuota> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RightOfUseQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<FallbackRemeasurementTemplate> deriveFallbackRemeasurementTemplatesFromQuota(List<RightOfUseQuota> items) {
        List<FallbackRemeasurementTemplate> out = new ArrayList<>();
        for (RightOfUseQuota item : items) {
            FallbackRemeasurementTemplate derived = FallbackRemeasurementTemplates.newFallbackRemeasurementTemplate(
                    item.getCode() + "-copy",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String balanceFallbackRemeasurementTemplate(FallbackRemeasurementTemplate item) {
        return RightOfUseScorePolicies.classifyRightOfUseScore(item.measuredValue());
    }
}
