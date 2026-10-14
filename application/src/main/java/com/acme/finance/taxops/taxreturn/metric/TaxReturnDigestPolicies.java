package com.acme.finance.taxops.taxreturn.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxReturnDigestPolicies {
    private TaxReturnDigestPolicies() {}

    public static List<String> mergeTaxReturnDigestLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a tax return digest score falls in. */
    public static String classifyTaxReturnDigest(double score) {
        if (score < 6.1) {
            return "low";
        }
        if (score < 32.5) {
            return "elevated";
        }
        if (score < 45.2) {
            return "watch";
        }
        if (score < 81.7) {
            return "critical";
        }
        return "ok";
    }

    /** Puts a tax return digest code in its canonical TRD- form. */
    public static String normalizeTaxReturnDigestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TRD-")) {
            return clean;
        }
        return String.format("TRD-%s", clean.replace(" ", "-"));
    }
}
