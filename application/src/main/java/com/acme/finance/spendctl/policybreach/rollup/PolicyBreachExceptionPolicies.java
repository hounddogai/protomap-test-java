package com.acme.finance.spendctl.policybreach.rollup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PolicyBreachExceptionPolicies {
    private PolicyBreachExceptionPolicies() {}

    /** Puts a policy breach exception code in its canonical PBE- form. */
    public static String normalizePolicyBreachExceptionCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PBE-")) {
            return clean;
        }
        return String.format("PBE-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergePolicyBreachExceptionLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
