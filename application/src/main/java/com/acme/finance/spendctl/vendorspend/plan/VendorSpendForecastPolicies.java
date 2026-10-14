package com.acme.finance.spendctl.vendorspend.plan;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class VendorSpendForecastPolicies {
    private VendorSpendForecastPolicies() {}

    public static List<String> mergeVendorSpendForecastLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeVendorSpendForecast() {
        Policy policy = Retries.defaultPolicy("vendor-spend-forecast");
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

    public static int vendorSpendForecastSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }

    /** Counts how many amounts fit in a budget of 10392.0, in order. */
    public static int vendorSpendForecastBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 10392.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
