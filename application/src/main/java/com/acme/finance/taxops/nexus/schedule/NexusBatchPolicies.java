package com.acme.finance.taxops.nexus.schedule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NexusBatchPolicies {
    private NexusBatchPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeNexusBatch() {
        Policy policy = Retries.defaultPolicy("nexus-batch");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 1);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Counts how many amounts fit in a budget of 66140.0, in order. */
    public static int nexusBatchBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 66140.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a nexus batch code in its canonical NB- form. */
    public static String normalizeNexusBatchCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("NB-")) {
            return clean;
        }
        return String.format("NB-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeNexusBatchLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
