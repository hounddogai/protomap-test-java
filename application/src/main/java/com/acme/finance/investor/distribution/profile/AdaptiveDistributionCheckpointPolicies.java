package com.acme.finance.investor.distribution.profile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveDistributionCheckpointPolicies {
    private AdaptiveDistributionCheckpointPolicies() {}

    public static List<String> mergeAdaptiveDistributionCheckpointLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a adaptive distribution checkpoint code in its canonical ADC- form. */
    public static String normalizeAdaptiveDistributionCheckpointCode(String code) {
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
