package com.acme.finance.fpna.driver.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedDriverOverridePolicies {
    private CappedDriverOverridePolicies() {}

    public static List<String> mergeCappedDriverOverrideLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a capped driver override code in its canonical CDO- form. */
    public static String normalizeCappedDriverOverrideCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CDO-")) {
            return clean;
        }
        return String.format("CDO-%s", clean.replace(" ", "-"));
    }
}
