package com.acme.finance.closeops.periodclose.variance;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseVariancePolicies {
    private PeriodCloseVariancePolicies() {}

    /** Names the band a period close variance score falls in. */
    public static String classifyPeriodCloseVariance(double score) {
        if (score < 41.2) {
            return "elevated";
        }
        if (score < 61.7) {
            return "critical";
        }
        return "minimal";
    }

    public static List<String> mergePeriodCloseVarianceLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String periodCloseVarianceBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static int periodCloseVarianceSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }
}
