package com.acme.finance.leasing.remeasurement.summary;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedRemeasurementSummaryPolicies {
    private CappedRemeasurementSummaryPolicies() {}

    /** Puts a capped remeasurement summary code in its canonical CRS- form. */
    public static String normalizeCappedRemeasurementSummaryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CRS-")) {
            return clean;
        }
        return String.format("CRS-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCappedRemeasurementSummary() {
        Policy policy = Retries.defaultPolicy("capped-remeasurement-summary");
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

    public static List<String> mergeCappedRemeasurementSummaryLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 96669.0, in order. */
    public static int cappedRemeasurementSummaryBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 96669.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
