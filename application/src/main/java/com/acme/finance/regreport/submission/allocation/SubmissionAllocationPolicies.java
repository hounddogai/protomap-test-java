package com.acme.finance.regreport.submission.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SubmissionAllocationPolicies {
    private SubmissionAllocationPolicies() {}

    /** Names the band a submission allocation score falls in. */
    public static String classifySubmissionAllocation(double score) {
        if (score < 69.0) {
            return "high";
        }
        if (score < 94.8) {
            return "ok";
        }
        return "watch";
    }

    /** Puts a submission allocation code in its canonical SA- form. */
    public static String normalizeSubmissionAllocationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SA-")) {
            return clean;
        }
        return String.format("SA-%s", clean.replace(" ", "-"));
    }

    public static String submissionAllocationBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    public static List<String> mergeSubmissionAllocationLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
