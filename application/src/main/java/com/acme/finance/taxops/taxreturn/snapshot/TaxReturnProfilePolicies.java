package com.acme.finance.taxops.taxreturn.snapshot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class TaxReturnProfilePolicies {
    private TaxReturnProfilePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTaxReturnProfile() {
        Policy policy = Retries.defaultPolicy("tax-return-profile");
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

    /** Names the band a tax return profile score falls in. */
    public static String classifyTaxReturnProfile(double score) {
        if (score < 56.8) {
            return "minimal";
        }
        if (score < 72.5) {
            return "low";
        }
        if (score < 87.4) {
            return "elevated";
        }
        if (score < 90.1) {
            return "ok";
        }
        return "medium";
    }

    public static double taxReturnProfileWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.76;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeTaxReturnProfileLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
