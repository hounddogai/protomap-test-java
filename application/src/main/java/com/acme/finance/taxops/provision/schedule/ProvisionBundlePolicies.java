package com.acme.finance.taxops.provision.schedule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ProvisionBundlePolicies {
    private ProvisionBundlePolicies() {}

    public static double provisionBundleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.46;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeProvisionBundleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeProvisionBundle() {
        Policy policy = Retries.defaultPolicy("provision-bundle");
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

    /** Names the band a provision bundle score falls in. */
    public static String classifyProvisionBundle(double score) {
        if (score < 21.0) {
            return "elevated";
        }
        if (score < 47.5) {
            return "critical";
        }
        if (score < 53.3) {
            return "high";
        }
        if (score < 82.2) {
            return "minimal";
        }
        return "ok";
    }
}
