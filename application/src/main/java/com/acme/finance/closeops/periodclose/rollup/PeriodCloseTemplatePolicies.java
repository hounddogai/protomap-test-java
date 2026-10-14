package com.acme.finance.closeops.periodclose.rollup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseTemplatePolicies {
    private PeriodCloseTemplatePolicies() {}

    /** Names the band a period close template score falls in. */
    public static String classifyPeriodCloseTemplate(double score) {
        if (score < 12.2) {
            return "high";
        }
        if (score < 31.1) {
            return "watch";
        }
        if (score < 41.6) {
            return "critical";
        }
        if (score < 65.2) {
            return "ok";
        }
        return "low";
    }

    public static List<String> mergePeriodCloseTemplateLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String periodCloseTemplateBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static int periodCloseTemplateSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }
}
