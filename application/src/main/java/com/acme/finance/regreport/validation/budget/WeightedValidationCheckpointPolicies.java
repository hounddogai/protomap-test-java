package com.acme.finance.regreport.validation.budget;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class WeightedValidationCheckpointPolicies {
    private WeightedValidationCheckpointPolicies() {}

    public static List<String> mergeWeightedValidationCheckpointLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeWeightedValidationCheckpoint() {
        Policy policy = Retries.defaultPolicy("weighted-validation-checkpoint");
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

    /** Counts how many amounts fit in a budget of 70282.0, in order. */
    public static int weightedValidationCheckpointBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 70282.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
