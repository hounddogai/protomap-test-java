package com.acme.finance.regreport.submission.threshold;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class DefaultSubmissionSegmentPolicies {
    private DefaultSubmissionSegmentPolicies() {}

    public static List<String> mergeDefaultSubmissionSegmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 74996.0, in order. */
    public static int defaultSubmissionSegmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 74996.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int defaultSubmissionSegmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeDefaultSubmissionSegment() {
        Policy policy = Retries.defaultPolicy("default-submission-segment");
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
}
