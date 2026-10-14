package com.acme.finance.regreport.filing.manualfilingcheckpoint;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ScheduledFilingProfilePolicies {
    private ScheduledFilingProfilePolicies() {}

    public static List<String> mergeScheduledFilingProfileLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a scheduled filing profile score falls in. */
    public static String classifyScheduledFilingProfile(double score) {
        if (score < 6.4) {
            return "medium";
        }
        if (score < 80.1) {
            return "critical";
        }
        return "low";
    }

    /** Counts how many amounts fit in a budget of 7895.0, in order. */
    public static int scheduledFilingProfileBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 7895.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeScheduledFilingProfile() {
        Policy policy = Retries.defaultPolicy("scheduled-filing-profile");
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
}
