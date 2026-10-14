package com.acme.finance.revrec.deferral.slot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DeferralOverridePolicies {
    private DeferralOverridePolicies() {}

    /** Puts a deferral override code in its canonical DO- form. */
    public static String normalizeDeferralOverrideCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DO-")) {
            return clean;
        }
        return String.format("DO-%s", clean.replace(" ", "-"));
    }

    /** Names the band a deferral override score falls in. */
    public static String classifyDeferralOverride(double score) {
        if (score < 20.4) {
            return "low";
        }
        if (score < 84.2) {
            return "minimal";
        }
        return "watch";
    }

    public static List<String> mergeDeferralOverrideLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
