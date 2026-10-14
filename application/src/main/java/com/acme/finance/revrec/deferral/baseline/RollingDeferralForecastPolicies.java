package com.acme.finance.revrec.deferral.baseline;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingDeferralForecastPolicies {
    private RollingDeferralForecastPolicies() {}

    /** Puts a rolling deferral forecast code in its canonical RDF- form. */
    public static String normalizeRollingDeferralForecastCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RDF-")) {
            return clean;
        }
        return String.format("RDF-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeRollingDeferralForecastLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
