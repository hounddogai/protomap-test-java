package com.acme.finance.fpna.allocation.bundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyAllocationDigestPolicies {
    private LegacyAllocationDigestPolicies() {}

    /** Puts a legacy allocation digest code in its canonical LAD- form. */
    public static String normalizeLegacyAllocationDigestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LAD-")) {
            return clean;
        }
        return String.format("LAD-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeLegacyAllocationDigestLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
