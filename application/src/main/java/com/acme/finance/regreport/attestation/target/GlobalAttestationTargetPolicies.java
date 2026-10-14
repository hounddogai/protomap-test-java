package com.acme.finance.regreport.attestation.target;

import java.util.List;
import java.util.Locale;

public final class GlobalAttestationTargetPolicies {
    private GlobalAttestationTargetPolicies() {}

    /** Counts how many amounts fit in a budget of 11668.0, in order. */
    public static int globalAttestationTargetBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 11668.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a global attestation target code in its canonical GAT- form. */
    public static String normalizeGlobalAttestationTargetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("GAT-")) {
            return clean;
        }
        return String.format("GAT-%s", clean.replace(" ", "-"));
    }
}
