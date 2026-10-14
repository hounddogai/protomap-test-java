package com.acme.finance.closeops.consolidation.request;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryConsolidationAgreementPolicies {
    private PrimaryConsolidationAgreementPolicies() {}

    /** Puts a primary consolidation agreement code in its canonical PCA- form. */
    public static String normalizePrimaryConsolidationAgreementCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PCA-")) {
            return clean;
        }
        return String.format("PCA-%s", clean.replace(" ", "-"));
    }

    public static double primaryConsolidationAgreementWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.64;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergePrimaryConsolidationAgreementLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
