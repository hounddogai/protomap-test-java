package com.acme.finance.fpna.variance.recorditem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VariancePolicyPolicies {
    private VariancePolicyPolicies() {}

    /** Puts a variance policy code in its canonical VP- form. */
    public static String normalizeVariancePolicyCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("VP-")) {
            return clean;
        }
        return String.format("VP-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeVariancePolicyLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
