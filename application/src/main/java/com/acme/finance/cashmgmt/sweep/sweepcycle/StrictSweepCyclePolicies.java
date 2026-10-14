package com.acme.finance.cashmgmt.sweep.sweepcycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictSweepCyclePolicies {
    private StrictSweepCyclePolicies() {}

    public static List<String> mergeStrictSweepCycleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a strict sweep cycle code in its canonical SSC- form. */
    public static String normalizeStrictSweepCycleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SSC-")) {
            return clean;
        }
        return String.format("SSC-%s", clean.replace(" ", "-"));
    }
}
