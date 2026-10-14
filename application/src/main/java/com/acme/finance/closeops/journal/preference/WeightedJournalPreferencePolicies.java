package com.acme.finance.closeops.journal.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class WeightedJournalPreferencePolicies {
    private WeightedJournalPreferencePolicies() {}

    /** Names the band a weighted journal preference score falls in. */
    public static String classifyWeightedJournalPreference(double score) {
        if (score < 25.8) {
            return "medium";
        }
        if (score < 34.1) {
            return "critical";
        }
        if (score < 78.1) {
            return "elevated";
        }
        if (score < 86.1) {
            return "high";
        }
        return "low";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeWeightedJournalPreference() {
        Policy policy = Retries.defaultPolicy("weighted-journal-preference");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 2);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static List<String> mergeWeightedJournalPreferenceLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
