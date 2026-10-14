package com.acme.finance.revrec.deferral.checkpoint;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveDeferralCheckpointPolicies {
    private AdaptiveDeferralCheckpointPolicies() {}

    public static List<String> mergeAdaptiveDeferralCheckpointLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double adaptiveDeferralCheckpointWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.15;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a adaptive deferral checkpoint code in its canonical ADC- form. */
    public static String normalizeAdaptiveDeferralCheckpointCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ADC-")) {
            return clean;
        }
        return String.format("ADC-%s", clean.replace(" ", "-"));
    }
}
