package com.acme.finance.spendctl.policybreach.mapping;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientPolicyBreachTargetPolicies {
    private LenientPolicyBreachTargetPolicies() {}

    public static double lenientPolicyBreachTargetWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.16;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeLenientPolicyBreachTargetLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a lenient policy breach target code in its canonical LPBT- form. */
    public static String normalizeLenientPolicyBreachTargetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LPBT-")) {
            return clean;
        }
        return String.format("LPBT-%s", clean.replace(" ", "-"));
    }
}
