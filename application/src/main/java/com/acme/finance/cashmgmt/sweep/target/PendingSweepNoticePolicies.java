package com.acme.finance.cashmgmt.sweep.target;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingSweepNoticePolicies {
    private PendingSweepNoticePolicies() {}

    public static List<String> mergePendingSweepNoticeLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a pending sweep notice code in its canonical PSN- form. */
    public static String normalizePendingSweepNoticeCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PSN-")) {
            return clean;
        }
        return String.format("PSN-%s", clean.replace(" ", "-"));
    }

    public static double pendingSweepNoticeWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.95;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
