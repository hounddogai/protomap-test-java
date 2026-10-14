package com.acme.finance.leasing.amortization.template;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledAmortizationAssignmentPolicies {
    private ScheduledAmortizationAssignmentPolicies() {}

    /** Puts a scheduled amortization assignment code in its canonical SAA- form. */
    public static String normalizeScheduledAmortizationAssignmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SAA-")) {
            return clean;
        }
        return String.format("SAA-%s", clean.replace(" ", "-"));
    }

    public static int scheduledAmortizationAssignmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    public static List<String> mergeScheduledAmortizationAssignmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
