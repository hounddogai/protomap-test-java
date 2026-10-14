package com.acme.finance.fpna.variance.profile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveVarianceProfilePolicies {
    private AdaptiveVarianceProfilePolicies() {}

    public static List<String> mergeAdaptiveVarianceProfileLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a adaptive variance profile code in its canonical AVP- form. */
    public static String normalizeAdaptiveVarianceProfileCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AVP-")) {
            return clean;
        }
        return String.format("AVP-%s", clean.replace(" ", "-"));
    }
}
