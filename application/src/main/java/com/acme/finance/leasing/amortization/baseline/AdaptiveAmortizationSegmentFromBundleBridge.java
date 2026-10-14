package com.acme.finance.leasing.amortization.baseline;

import com.acme.finance.leasing.amortization.amortizationoverride.AmortizationTemplatePolicies;
import com.acme.finance.leasing.amortization.amortizationoverride.ManualAmortizationBundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AdaptiveAmortizationSegmentFromBundleBridge {
    private AdaptiveAmortizationSegmentFromBundleBridge() {}

    public static Map<String, Double> summarizeManualAmortizationBundlesForSegment(List<ManualAmortizationBundle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualAmortizationBundle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<AdaptiveAmortizationSegment> deriveAdaptiveAmortizationSegmentsFromBundle(List<ManualAmortizationBundle> items) {
        List<AdaptiveAmortizationSegment> out = new ArrayList<>();
        for (ManualAmortizationBundle item : items) {
            AdaptiveAmortizationSegment derived = AdaptiveAmortizationSegments.newAdaptiveAmortizationSegment(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scoreAdaptiveAmortizationSegment(AdaptiveAmortizationSegment item) {
        return AmortizationTemplatePolicies.normalizeAmortizationTemplateCode(item.getCode());
    }
}
