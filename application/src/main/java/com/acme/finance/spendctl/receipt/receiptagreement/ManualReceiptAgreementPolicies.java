package com.acme.finance.spendctl.receipt.receiptagreement;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class ManualReceiptAgreementPolicies {
    private ManualReceiptAgreementPolicies() {}

    /** Puts a manual receipt agreement code in its canonical MRA- form. */
    public static String normalizeManualReceiptAgreementCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("MRA-")) {
            return clean;
        }
        return String.format("MRA-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 50885.0, in order. */
    public static int manualReceiptAgreementBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 50885.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double manualReceiptAgreementWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 1.14;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
