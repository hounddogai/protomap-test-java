package com.acme.finance.leasing.amortization.template;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AmortizationProfilePolicies {
    private AmortizationProfilePolicies() {}

    /** Puts a amortization profile code in its canonical AP- form. */
    public static String normalizeAmortizationProfileCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AP-")) {
            return clean;
        }
        return String.format("AP-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeAmortizationProfileLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
