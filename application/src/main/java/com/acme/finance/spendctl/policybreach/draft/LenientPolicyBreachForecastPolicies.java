package com.acme.finance.spendctl.policybreach.draft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientPolicyBreachForecastPolicies {
    private LenientPolicyBreachForecastPolicies() {}

    public static double lenientPolicyBreachForecastWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.65;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeLenientPolicyBreachForecastLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a lenient policy breach forecast code in its canonical LPBF- form. */
    public static String normalizeLenientPolicyBreachForecastCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LPBF-")) {
            return clean;
        }
        return String.format("LPBF-%s", clean.replace(" ", "-"));
    }
}
