package com.acme.finance.fpna.variance.bundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VarianceCyclePolicies {
    private VarianceCyclePolicies() {}

    public static List<String> mergeVarianceCycleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a variance cycle code in its canonical VC- form. */
    public static String normalizeVarianceCycleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("VC-")) {
            return clean;
        }
        return String.format("VC-%s", clean.replace(" ", "-"));
    }
}
