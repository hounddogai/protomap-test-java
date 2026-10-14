package com.acme.finance.leasing.renewal.renewalschedule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictRenewalSchedulePolicies {
    private StrictRenewalSchedulePolicies() {}

    /** Puts a strict renewal schedule code in its canonical SRS- form. */
    public static String normalizeStrictRenewalScheduleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SRS-")) {
            return clean;
        }
        return String.format("SRS-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeStrictRenewalScheduleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
