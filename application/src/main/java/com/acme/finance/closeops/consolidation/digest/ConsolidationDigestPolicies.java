package com.acme.finance.closeops.consolidation.digest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ConsolidationDigestPolicies {
    private ConsolidationDigestPolicies() {}

    public static List<String> mergeConsolidationDigestLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a consolidation digest code in its canonical CD- form. */
    public static String normalizeConsolidationDigestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CD-")) {
            return clean;
        }
        return String.format("CD-%s", clean.replace(" ", "-"));
    }
}
