package com.acme.finance.credit.limitbreach.bundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ScheduledLimitBreachSegmentPolicies {
    private ScheduledLimitBreachSegmentPolicies() {}

    /** Names the band a scheduled limit breach segment score falls in. */
    public static String classifyScheduledLimitBreachSegment(double score) {
        if (score < 14.7) {
            return "watch";
        }
        if (score < 21.7) {
            return "critical";
        }
        if (score < 40.7) {
            return "ok";
        }
        if (score < 68.6) {
            return "medium";
        }
        return "minimal";
    }

    public static double scheduledLimitBreachSegmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.26;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeScheduledLimitBreachSegment() {
        Policy policy = Retries.defaultPolicy("scheduled-limit-breach-segment");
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

    public static List<String> mergeScheduledLimitBreachSegmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
