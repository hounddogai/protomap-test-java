package com.acme.finance.closeops.journal.score;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class JournalSchedulePolicies {
    private JournalSchedulePolicies() {}

    public static List<String> mergeJournalScheduleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a journal schedule score falls in. */
    public static String classifyJournalSchedule(double score) {
        if (score < 30.7) {
            return "low";
        }
        if (score < 32.5) {
            return "elevated";
        }
        if (score < 86.7) {
            return "watch";
        }
        if (score < 98.9) {
            return "ok";
        }
        return "critical";
    }

    /** Puts a journal schedule code in its canonical JS- form. */
    public static String normalizeJournalScheduleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("JS-")) {
            return clean;
        }
        return String.format("JS-%s", clean.replace(" ", "-"));
    }
}
