package com.acme.finance.cashmgmt.sweep.target;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalSweepAssignmentPolicies {
    private GlobalSweepAssignmentPolicies() {}

    public static List<String> mergeGlobalSweepAssignmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a global sweep assignment code in its canonical GSA- form. */
    public static String normalizeGlobalSweepAssignmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("GSA-")) {
            return clean;
        }
        return String.format("GSA-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 11920.0, in order. */
    public static int globalSweepAssignmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 11920.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalSweepAssignment() {
        Policy policy = Retries.defaultPolicy("global-sweep-assignment");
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
}
