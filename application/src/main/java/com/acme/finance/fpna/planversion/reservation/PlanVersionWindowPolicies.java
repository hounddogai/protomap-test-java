package com.acme.finance.fpna.planversion.reservation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PlanVersionWindowPolicies {
    private PlanVersionWindowPolicies() {}

    /** Puts a plan version window code in its canonical PVW- form. */
    public static String normalizePlanVersionWindowCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PVW-")) {
            return clean;
        }
        return String.format("PVW-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergePlanVersionWindowLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
