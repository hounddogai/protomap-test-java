package com.acme.finance.taxops.withholding.slot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WithholdingAgreementPolicies {
    private WithholdingAgreementPolicies() {}

    public static int withholdingAgreementSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    /** Puts a withholding agreement code in its canonical WA- form. */
    public static String normalizeWithholdingAgreementCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WA-")) {
            return clean;
        }
        return String.format("WA-%s", clean.replace(" ", "-"));
    }

    public static String withholdingAgreementBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static List<String> mergeWithholdingAgreementLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
