package com.acme.finance.investor.fund.fundsnapshot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveFundAuditPolicies {
    private AdaptiveFundAuditPolicies() {}

    /** Puts a adaptive fund audit code in its canonical AFA- form. */
    public static String normalizeAdaptiveFundAuditCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AFA-")) {
            return clean;
        }
        return String.format("AFA-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeAdaptiveFundAuditLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
