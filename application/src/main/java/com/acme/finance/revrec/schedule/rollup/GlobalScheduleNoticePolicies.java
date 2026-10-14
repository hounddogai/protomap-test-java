package com.acme.finance.revrec.schedule.rollup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalScheduleNoticePolicies {
    private GlobalScheduleNoticePolicies() {}

    public static List<String> mergeGlobalScheduleNoticeLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a global schedule notice code in its canonical GSN- form. */
    public static String normalizeGlobalScheduleNoticeCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("GSN-")) {
            return clean;
        }
        return String.format("GSN-%s", clean.replace(" ", "-"));
    }

    public static String globalScheduleNoticeBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
