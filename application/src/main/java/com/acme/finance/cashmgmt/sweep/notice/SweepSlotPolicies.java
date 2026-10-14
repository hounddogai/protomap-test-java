package com.acme.finance.cashmgmt.sweep.notice;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SweepSlotPolicies {
    private SweepSlotPolicies() {}

    public static String sweepSlotBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Names the band a sweep slot score falls in. */
    public static String classifySweepSlot(double score) {
        if (score < 7.1) {
            return "watch";
        }
        if (score < 11.4) {
            return "low";
        }
        if (score < 37.9) {
            return "critical";
        }
        if (score < 83.1) {
            return "high";
        }
        return "medium";
    }

    public static List<String> mergeSweepSlotLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a sweep slot code in its canonical SS- form. */
    public static String normalizeSweepSlotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SS-")) {
            return clean;
        }
        return String.format("SS-%s", clean.replace(" ", "-"));
    }
}
