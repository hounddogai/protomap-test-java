package com.acme.finance.revrec.contract.ledger;

import java.util.List;
import java.util.Locale;

public final class ContractLedgerPolicies {
    private ContractLedgerPolicies() {}

    public static int contractLedgerSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 60;
    }

    /** Puts a contract ledger code in its canonical CL- form. */
    public static String normalizeContractLedgerCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CL-")) {
            return clean;
        }
        return String.format("CL-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 76063.0, in order. */
    public static int contractLedgerBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 76063.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
