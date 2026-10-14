package com.acme.finance.spendctl.policybreach.ledger;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PolicyBreachMetricPolicies {
    private PolicyBreachMetricPolicies() {}

    public static List<String> mergePolicyBreachMetricLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a policy breach metric code in its canonical PBM- form. */
    public static String normalizePolicyBreachMetricCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PBM-")) {
            return clean;
        }
        return String.format("PBM-%s", clean.replace(" ", "-"));
    }
}
