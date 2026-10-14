package com.acme.finance.investor.allocation.item;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyAllocationBaselinePolicies {
    private LegacyAllocationBaselinePolicies() {}

    /** Puts a legacy allocation baseline code in its canonical LAB- form. */
    public static String normalizeLegacyAllocationBaselineCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LAB-")) {
            return clean;
        }
        return String.format("LAB-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeLegacyAllocationBaselineLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
