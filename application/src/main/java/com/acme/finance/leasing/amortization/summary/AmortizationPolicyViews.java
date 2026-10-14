package com.acme.finance.leasing.amortization.summary;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AmortizationPolicyViews {
    private AmortizationPolicyViews() {}

    public static AmortizationPolicyView toAmortizationPolicyView(AmortizationPolicy item) {
        return new AmortizationPolicyView(
                item.getCode(),
                item.getName(),
                String.valueOf(item.isApproved()),
                Integer.toString(item.getGraceDays()),
                String.valueOf(item.isPinned()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AmortizationPolicyView> toAmortizationPolicyViews(List<AmortizationPolicy> items) {
        List<AmortizationPolicyView> views = new ArrayList<>();
        for (AmortizationPolicy item : items) {
            views.add(toAmortizationPolicyView(item));
        }
        return views;
    }

    public static double sumAmortizationPolicyView(AmortizationPolicyView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        return (double) parsedGraceDays;
    }
}
