package com.acme.finance.investor.capitalcall.calltier;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedCapitalCallTierPolicies {
    private CappedCapitalCallTierPolicies() {}

    /** Puts a capped capital call tier code in its canonical CCCT- form. */
    public static String normalizeCappedCapitalCallTierCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CCCT-")) {
            return clean;
        }
        return String.format("CCCT-%s", clean.replace(" ", "-"));
    }

    /** Names the band a capped capital call tier score falls in. */
    public static String classifyCappedCapitalCallTier(double score) {
        if (score < 34.9) {
            return "minimal";
        }
        if (score < 62.8) {
            return "elevated";
        }
        if (score < 84.3) {
            return "high";
        }
        return "critical";
    }

    public static String cappedCapitalCallTierBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static List<String> mergeCappedCapitalCallTierLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
