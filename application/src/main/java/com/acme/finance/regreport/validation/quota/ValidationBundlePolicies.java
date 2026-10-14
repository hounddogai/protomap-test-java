package com.acme.finance.regreport.validation.quota;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ValidationBundlePolicies {
    private ValidationBundlePolicies() {}

    /** Puts a validation bundle code in its canonical VB- form. */
    public static String normalizeValidationBundleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("VB-")) {
            return clean;
        }
        return String.format("VB-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeValidationBundleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static int validationBundleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }
}
