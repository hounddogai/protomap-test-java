package com.acme.finance.leasing.amortization.cycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class CappedAmortizationReservationPolicies {
    private CappedAmortizationReservationPolicies() {}

    public static List<String> mergeCappedAmortizationReservationLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 58384.0, in order. */
    public static int cappedAmortizationReservationBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 58384.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int cappedAmortizationReservationSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }
}
