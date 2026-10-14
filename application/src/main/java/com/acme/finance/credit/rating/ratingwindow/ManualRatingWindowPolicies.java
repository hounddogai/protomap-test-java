package com.acme.finance.credit.rating.ratingwindow;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualRatingWindowPolicies {
    private ManualRatingWindowPolicies() {}

    /** Puts a manual rating window code in its canonical MRW- form. */
    public static String normalizeManualRatingWindowCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("MRW-")) {
            return clean;
        }
        return String.format("MRW-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeManualRatingWindowLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
