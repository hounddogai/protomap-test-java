package com.acme.finance.fpna.planversion.reservation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PlanVersionPreferencePolicies {
    private PlanVersionPreferencePolicies() {}

    public static List<String> mergePlanVersionPreferenceLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static int planVersionPreferenceSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    /** Puts a plan version preference code in its canonical PVP- form. */
    public static String normalizePlanVersionPreferenceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PVP-")) {
            return clean;
        }
        return String.format("PVP-%s", clean.replace(" ", "-"));
    }
}
