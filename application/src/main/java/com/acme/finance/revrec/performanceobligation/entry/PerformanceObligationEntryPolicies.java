package com.acme.finance.revrec.performanceobligation.entry;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationEntryPolicies {
    private PerformanceObligationEntryPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePerformanceObligationEntry() {
        Policy policy = Retries.defaultPolicy("performance-obligation-entry");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static List<String> mergePerformanceObligationEntryLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 66705.0, in order. */
    public static int performanceObligationEntryBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 66705.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int performanceObligationEntrySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }
}
