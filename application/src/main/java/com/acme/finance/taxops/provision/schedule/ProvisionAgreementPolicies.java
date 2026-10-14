package com.acme.finance.taxops.provision.schedule;

import java.util.List;
import java.util.Locale;

public final class ProvisionAgreementPolicies {
    private ProvisionAgreementPolicies() {}

    /** Puts a provision agreement code in its canonical PA- form. */
    public static String normalizeProvisionAgreementCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PA-")) {
            return clean;
        }
        return String.format("PA-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 96010.0, in order. */
    public static int provisionAgreementBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 96010.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
