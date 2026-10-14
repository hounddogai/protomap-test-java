package com.acme.finance.fpna.headcountplan.defaultplanledger;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackHeadcountPlanAdjustmentPolicies {
    private FallbackHeadcountPlanAdjustmentPolicies() {}

    public static int fallbackHeadcountPlanAdjustmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    public static List<String> mergeFallbackHeadcountPlanAdjustmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a fallback headcount plan adjustment code in its canonical FHPA- form. */
    public static String normalizeFallbackHeadcountPlanAdjustmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FHPA-")) {
            return clean;
        }
        return String.format("FHPA-%s", clean.replace(" ", "-"));
    }

    public static String fallbackHeadcountPlanAdjustmentBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
