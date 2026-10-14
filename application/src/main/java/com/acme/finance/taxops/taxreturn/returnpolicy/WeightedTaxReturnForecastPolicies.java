package com.acme.finance.taxops.taxreturn.returnpolicy;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class WeightedTaxReturnForecastPolicies {
    private WeightedTaxReturnForecastPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeWeightedTaxReturnForecast() {
        Policy policy = Retries.defaultPolicy("weighted-tax-return-forecast");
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

    public static List<String> mergeWeightedTaxReturnForecastLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
