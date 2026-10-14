package com.acme.finance.credit.exposure.threshold;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ExposureRollupPolicies {
    private ExposureRollupPolicies() {}

    /** Puts a exposure rollup code in its canonical ER- form. */
    public static String normalizeExposureRollupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ER-")) {
            return clean;
        }
        return String.format("ER-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeExposureRollupLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static int exposureRollupSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }
}
