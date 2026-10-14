package com.acme.finance.closeops.accrual.assignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalAccrualAssignmentPolicies {
    private GlobalAccrualAssignmentPolicies() {}

    public static List<String> mergeGlobalAccrualAssignmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a global accrual assignment code in its canonical GAA- form. */
    public static String normalizeGlobalAccrualAssignmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("GAA-")) {
            return clean;
        }
        return String.format("GAA-%s", clean.replace(" ", "-"));
    }
}
