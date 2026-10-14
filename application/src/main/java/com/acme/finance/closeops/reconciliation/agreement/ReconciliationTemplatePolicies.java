package com.acme.finance.closeops.reconciliation.agreement;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ReconciliationTemplatePolicies {
    private ReconciliationTemplatePolicies() {}

    public static int reconciliationTemplateSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    public static String reconciliationTemplateBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Puts a reconciliation template code in its canonical RT- form. */
    public static String normalizeReconciliationTemplateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RT-")) {
            return clean;
        }
        return String.format("RT-%s", clean.replace(" ", "-"));
    }
}
