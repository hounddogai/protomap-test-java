package com.acme.finance.leasing.remeasurement.rollup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RemeasurementPreferencePolicies {
    private RemeasurementPreferencePolicies() {}

    /** Puts a remeasurement preference code in its canonical RP- form. */
    public static String normalizeRemeasurementPreferenceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RP-")) {
            return clean;
        }
        return String.format("RP-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeRemeasurementPreferenceLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
