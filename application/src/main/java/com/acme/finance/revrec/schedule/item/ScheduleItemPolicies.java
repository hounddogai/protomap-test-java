package com.acme.finance.revrec.schedule.item;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduleItemPolicies {
    private ScheduleItemPolicies() {}

    /** Puts a schedule item code in its canonical SI- form. */
    public static String normalizeScheduleItemCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SI-")) {
            return clean;
        }
        return String.format("SI-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeScheduleItemLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
