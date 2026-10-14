package com.acme.finance.taxops.nexus.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class LenientNexusMetricPolicies {
    private LenientNexusMetricPolicies() {}

    public static List<String> mergeLenientNexusMetricLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static int lenientNexusMetricSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    public static String lenientNexusMetricBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Names the band a lenient nexus metric score falls in. */
    public static String classifyLenientNexusMetric(double score) {
        if (score < 5.6) {
            return "elevated";
        }
        if (score < 46.6) {
            return "minimal";
        }
        return "ok";
    }
}
