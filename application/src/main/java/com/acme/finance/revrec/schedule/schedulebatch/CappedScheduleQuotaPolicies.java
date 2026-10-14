package com.acme.finance.revrec.schedule.schedulebatch;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedScheduleQuotaPolicies {
    private CappedScheduleQuotaPolicies() {}

    /** Puts a capped schedule quota code in its canonical CSQ- form. */
    public static String normalizeCappedScheduleQuotaCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CSQ-")) {
            return clean;
        }
        return String.format("CSQ-%s", clean.replace(" ", "-"));
    }

    public static double cappedScheduleQuotaWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.61;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeCappedScheduleQuotaLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
