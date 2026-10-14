package com.acme.finance.taxops.withholding.review;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class GlobalWithholdingDigestPolicies {
    private GlobalWithholdingDigestPolicies() {}

    /** Counts how many amounts fit in a budget of 15578.0, in order. */
    public static int globalWithholdingDigestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 15578.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergeGlobalWithholdingDigestLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a global withholding digest score falls in. */
    public static String classifyGlobalWithholdingDigest(double score) {
        if (score < 10.9) {
            return "high";
        }
        if (score < 68.0) {
            return "elevated";
        }
        return "watch";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalWithholdingDigest() {
        Policy policy = Retries.defaultPolicy("global-withholding-digest");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 4);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
