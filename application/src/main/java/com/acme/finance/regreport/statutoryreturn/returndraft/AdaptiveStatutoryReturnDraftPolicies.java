package com.acme.finance.regreport.statutoryreturn.returndraft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class AdaptiveStatutoryReturnDraftPolicies {
    private AdaptiveStatutoryReturnDraftPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAdaptiveStatutoryReturnDraft() {
        Policy policy = Retries.defaultPolicy("adaptive-statutory-return-draft");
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

    public static List<String> mergeAdaptiveStatutoryReturnDraftLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 63243.0, in order. */
    public static int adaptiveStatutoryReturnDraftBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 63243.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
