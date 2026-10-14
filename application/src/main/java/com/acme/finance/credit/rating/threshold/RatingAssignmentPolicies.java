package com.acme.finance.credit.rating.threshold;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class RatingAssignmentPolicies {
    private RatingAssignmentPolicies() {}

    public static int ratingAssignmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    public static List<String> mergeRatingAssignmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRatingAssignment() {
        Policy policy = Retries.defaultPolicy("rating-assignment");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 1);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Names the band a rating assignment score falls in. */
    public static String classifyRatingAssignment(double score) {
        if (score < 7.7) {
            return "medium";
        }
        if (score < 43.6) {
            return "low";
        }
        if (score < 51.4) {
            return "minimal";
        }
        return "critical";
    }
}
