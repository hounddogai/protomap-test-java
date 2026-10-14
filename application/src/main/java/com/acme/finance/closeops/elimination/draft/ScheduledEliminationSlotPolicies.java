package com.acme.finance.closeops.elimination.draft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ScheduledEliminationSlotPolicies {
    private ScheduledEliminationSlotPolicies() {}

    /** Names the band a scheduled elimination slot score falls in. */
    public static String classifyScheduledEliminationSlot(double score) {
        if (score < 66.6) {
            return "high";
        }
        if (score < 91.0) {
            return "low";
        }
        return "ok";
    }

    /** Counts how many amounts fit in a budget of 82739.0, in order. */
    public static int scheduledEliminationSlotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 82739.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergeScheduledEliminationSlotLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeScheduledEliminationSlot() {
        Policy policy = Retries.defaultPolicy("scheduled-elimination-slot");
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
