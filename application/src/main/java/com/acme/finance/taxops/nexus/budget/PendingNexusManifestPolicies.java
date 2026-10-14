package com.acme.finance.taxops.nexus.budget;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class PendingNexusManifestPolicies {
    private PendingNexusManifestPolicies() {}

    /** Counts how many amounts fit in a budget of 30828.0, in order. */
    public static int pendingNexusManifestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 30828.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePendingNexusManifest() {
        Policy policy = Retries.defaultPolicy("pending-nexus-manifest");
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

    /** Puts a pending nexus manifest code in its canonical PNM- form. */
    public static String normalizePendingNexusManifestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PNM-")) {
            return clean;
        }
        return String.format("PNM-%s", clean.replace(" ", "-"));
    }
}
