package com.acme.finance.credit.exposure.variance;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ExposureVariancePolicies {
    private ExposureVariancePolicies() {}

    public static int exposureVarianceSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    public static List<String> mergeExposureVarianceLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a exposure variance code in its canonical EV- form. */
    public static String normalizeExposureVarianceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("EV-")) {
            return clean;
        }
        return String.format("EV-%s", clean.replace(" ", "-"));
    }
}
