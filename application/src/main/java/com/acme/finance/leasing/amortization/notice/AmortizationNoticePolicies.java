package com.acme.finance.leasing.amortization.notice;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AmortizationNoticePolicies {
    private AmortizationNoticePolicies() {}

    /** Puts a amortization notice code in its canonical AN- form. */
    public static String normalizeAmortizationNoticeCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AN-")) {
            return clean;
        }
        return String.format("AN-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeAmortizationNoticeLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
