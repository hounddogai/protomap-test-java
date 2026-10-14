package com.acme.finance.taxops.taxreturn.returngroup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class RegionalTaxReturnProfilePolicies {
    private RegionalTaxReturnProfilePolicies() {}

    /** Counts how many amounts fit in a budget of 3970.0, in order. */
    public static int regionalTaxReturnProfileBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 3970.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeRegionalTaxReturnProfile() {
        Policy policy = Retries.defaultPolicy("regional-tax-return-profile");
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

    /** Names the band a regional tax return profile score falls in. */
    public static String classifyRegionalTaxReturnProfile(double score) {
        if (score < 10.7) {
            return "ok";
        }
        if (score < 14.0) {
            return "critical";
        }
        if (score < 40.9) {
            return "low";
        }
        if (score < 99.6) {
            return "medium";
        }
        return "high";
    }

    public static List<String> mergeRegionalTaxReturnProfileLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
