package com.acme.finance.closeops.journal.agreement;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class JournalDigestPolicies {
    private JournalDigestPolicies() {}

    public static List<String> mergeJournalDigestLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a journal digest score falls in. */
    public static String classifyJournalDigest(double score) {
        if (score < 38.9) {
            return "ok";
        }
        if (score < 81.8) {
            return "watch";
        }
        return "low";
    }

    /** Puts a journal digest code in its canonical JD- form. */
    public static String normalizeJournalDigestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("JD-")) {
            return clean;
        }
        return String.format("JD-%s", clean.replace(" ", "-"));
    }
}
