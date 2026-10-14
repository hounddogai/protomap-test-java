package com.acme.finance.cashmgmt.bankstatement.rollup;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class BankStatementReservationPolicies {
    private BankStatementReservationPolicies() {}

    public static String bankStatementReservationBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Counts how many amounts fit in a budget of 63443.0, in order. */
    public static int bankStatementReservationBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 63443.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
