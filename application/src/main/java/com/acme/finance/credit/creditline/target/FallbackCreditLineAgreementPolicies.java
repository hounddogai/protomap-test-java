package com.acme.finance.credit.creditline.target;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackCreditLineAgreementPolicies {
    private FallbackCreditLineAgreementPolicies() {}

    public static String fallbackCreditLineAgreementBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static double fallbackCreditLineAgreementWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 2.09;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a fallback credit line agreement code in its canonical FCLA- form. */
    public static String normalizeFallbackCreditLineAgreementCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FCLA-")) {
            return clean;
        }
        return String.format("FCLA-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeFallbackCreditLineAgreementLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
