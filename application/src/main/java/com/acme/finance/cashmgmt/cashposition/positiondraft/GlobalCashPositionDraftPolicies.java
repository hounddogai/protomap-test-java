package com.acme.finance.cashmgmt.cashposition.positiondraft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalCashPositionDraftPolicies {
    private GlobalCashPositionDraftPolicies() {}

    /** Names the band a global cash position draft score falls in. */
    public static String classifyGlobalCashPositionDraft(double score) {
        if (score < 67.7) {
            return "minimal";
        }
        if (score < 71.2) {
            return "high";
        }
        return "ok";
    }

    /** Puts a global cash position draft code in its canonical GCPD- form. */
    public static String normalizeGlobalCashPositionDraftCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("GCPD-")) {
            return clean;
        }
        return String.format("GCPD-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeGlobalCashPositionDraftLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
