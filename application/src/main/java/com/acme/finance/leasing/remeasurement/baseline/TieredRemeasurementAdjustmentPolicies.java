package com.acme.finance.leasing.remeasurement.baseline;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredRemeasurementAdjustmentPolicies {
    private TieredRemeasurementAdjustmentPolicies() {}

    public static List<String> mergeTieredRemeasurementAdjustmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double tieredRemeasurementAdjustmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.25;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a tiered remeasurement adjustment code in its canonical TRA- form. */
    public static String normalizeTieredRemeasurementAdjustmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TRA-")) {
            return clean;
        }
        return String.format("TRA-%s", clean.replace(" ", "-"));
    }
}
