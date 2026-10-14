package com.acme.finance.revrec.contract.cycle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ContractAssignmentPolicies {
    private ContractAssignmentPolicies() {}

    public static double contractAssignmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.31;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a contract assignment code in its canonical CA- form. */
    public static String normalizeContractAssignmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CA-")) {
            return clean;
        }
        return String.format("CA-%s", clean.replace(" ", "-"));
    }

    public static int contractAssignmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }
}
