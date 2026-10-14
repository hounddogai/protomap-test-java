package com.acme.finance.credit.covenant.covenantrecord;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualCovenantRecordPolicies {
    private ManualCovenantRecordPolicies() {}

    /** Puts a manual covenant record code in its canonical MCR- form. */
    public static String normalizeManualCovenantRecordCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("MCR-")) {
            return clean;
        }
        return String.format("MCR-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeManualCovenantRecordLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static int manualCovenantRecordSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }
}
