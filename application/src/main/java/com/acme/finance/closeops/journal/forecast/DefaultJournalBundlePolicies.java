package com.acme.finance.closeops.journal.forecast;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class DefaultJournalBundlePolicies {
    private DefaultJournalBundlePolicies() {}

    public static String defaultJournalBundleBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Names the band a default journal bundle score falls in. */
    public static String classifyDefaultJournalBundle(double score) {
        if (score < 9.7) {
            return "high";
        }
        if (score < 55.0) {
            return "watch";
        }
        return "low";
    }

    public static List<String> mergeDefaultJournalBundleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
