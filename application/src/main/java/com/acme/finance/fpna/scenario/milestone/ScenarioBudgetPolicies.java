package com.acme.finance.fpna.scenario.milestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ScenarioBudgetPolicies {
    private ScenarioBudgetPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeScenarioBudget() {
        Policy policy = Retries.defaultPolicy("scenario-budget");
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

    /** Names the band a scenario budget score falls in. */
    public static String classifyScenarioBudget(double score) {
        if (score < 62.2) {
            return "elevated";
        }
        if (score < 95.6) {
            return "medium";
        }
        return "watch";
    }

    public static List<String> mergeScenarioBudgetLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
