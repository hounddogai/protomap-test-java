package com.acme.finance.closeops.journal.journalmapping;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveJournalMappingPolicies {
    private AdaptiveJournalMappingPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAdaptiveJournalMapping() {
        Policy policy = Retries.defaultPolicy("adaptive-journal-mapping");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static String adaptiveJournalMappingBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static List<String> mergeAdaptiveJournalMappingLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a adaptive journal mapping code in its canonical AJM- form. */
    public static String normalizeAdaptiveJournalMappingCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AJM-")) {
            return clean;
        }
        return String.format("AJM-%s", clean.replace(" ", "-"));
    }
}
