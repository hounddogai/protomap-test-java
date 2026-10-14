package com.acme.finance.credit.limitbreach.milestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingLimitBreachMilestonePolicies {
    private RollingLimitBreachMilestonePolicies() {}

    public static List<String> mergeRollingLimitBreachMilestoneLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a rolling limit breach milestone code in its canonical RLBM- form. */
    public static String normalizeRollingLimitBreachMilestoneCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RLBM-")) {
            return clean;
        }
        return String.format("RLBM-%s", clean.replace(" ", "-"));
    }
}
