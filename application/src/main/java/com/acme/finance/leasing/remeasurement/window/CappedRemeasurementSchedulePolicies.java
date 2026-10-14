package com.acme.finance.leasing.remeasurement.window;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedRemeasurementSchedulePolicies {
    private CappedRemeasurementSchedulePolicies() {}

    /** Puts a capped remeasurement schedule code in its canonical CRS- form. */
    public static String normalizeCappedRemeasurementScheduleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CRS-")) {
            return clean;
        }
        return String.format("CRS-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 81225.0, in order. */
    public static int cappedRemeasurementScheduleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 81225.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCappedRemeasurementSchedule() {
        Policy policy = Retries.defaultPolicy("capped-remeasurement-schedule");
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

    public static List<String> mergeCappedRemeasurementScheduleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
