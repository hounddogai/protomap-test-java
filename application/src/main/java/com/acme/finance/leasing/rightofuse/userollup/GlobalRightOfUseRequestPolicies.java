package com.acme.finance.leasing.rightofuse.userollup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class GlobalRightOfUseRequestPolicies {
    private GlobalRightOfUseRequestPolicies() {}

    /** Counts how many amounts fit in a budget of 89456.0, in order. */
    public static int globalRightOfUseRequestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 89456.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalRightOfUseRequest() {
        Policy policy = Retries.defaultPolicy("global-right-of-use-request");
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

    public static List<String> mergeGlobalRightOfUseRequestLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a global right of use request score falls in. */
    public static String classifyGlobalRightOfUseRequest(double score) {
        if (score < 51.9) {
            return "critical";
        }
        if (score < 76.8) {
            return "minimal";
        }
        return "low";
    }
}
