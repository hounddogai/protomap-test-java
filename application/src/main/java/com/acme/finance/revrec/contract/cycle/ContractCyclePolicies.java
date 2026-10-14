package com.acme.finance.revrec.contract.cycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ContractCyclePolicies {
    private ContractCyclePolicies() {}

    public static List<String> mergeContractCycleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String contractCycleBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeContractCycle() {
        Policy policy = Retries.defaultPolicy("contract-cycle");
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

    /** Names the band a contract cycle score falls in. */
    public static String classifyContractCycle(double score) {
        if (score < 5.4) {
            return "watch";
        }
        if (score < 52.4) {
            return "critical";
        }
        if (score < 73.4) {
            return "medium";
        }
        return "elevated";
    }
}
