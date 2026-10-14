package com.acme.finance.taxops.nexus.metric;

import com.acme.finance.taxops.nexus.schedule.FallbackNexusSegment;
import com.acme.finance.taxops.nexus.schedule.NexusBatchPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LenientNexusMetricFromSegmentBridge {
    private LenientNexusMetricFromSegmentBridge() {}

    public static Map<String, Double> summarizeFallbackNexusSegmentsForMetric(List<FallbackNexusSegment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackNexusSegment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<LenientNexusMetric> deriveLenientNexusMetricsFromSegment(List<FallbackNexusSegment> items) {
        List<LenientNexusMetric> out = new ArrayList<>();
        for (FallbackNexusSegment item : items) {
            LenientNexusMetric derived = LenientNexusMetrics.newLenientNexusMetric(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String estimateLenientNexusMetric(LenientNexusMetric item) {
        return NexusBatchPolicies.normalizeNexusBatchCode(item.getCode());
    }
}
