package com.acme.finance.closeops.elimination.segment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyEliminationRollupPolicies {
    private LegacyEliminationRollupPolicies() {}

    /** Puts a legacy elimination rollup code in its canonical LER- form. */
    public static String normalizeLegacyEliminationRollupCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LER-")) {
            return clean;
        }
        return String.format("LER-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeLegacyEliminationRollupLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
