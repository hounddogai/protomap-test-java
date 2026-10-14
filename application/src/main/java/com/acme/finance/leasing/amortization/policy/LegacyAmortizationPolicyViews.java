package com.acme.finance.leasing.amortization.policy;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyAmortizationPolicyViews {
    private LegacyAmortizationPolicyViews() {}

    public static LegacyAmortizationPolicyView toLegacyAmortizationPolicyView(LegacyAmortizationPolicy item) {
        return new LegacyAmortizationPolicyView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getInvoiceRef(),
                item.getOwnerId(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getCapacity()),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyAmortizationPolicyView> toLegacyAmortizationPolicyViews(List<LegacyAmortizationPolicy> items) {
        List<LegacyAmortizationPolicyView> views = new ArrayList<>();
        for (LegacyAmortizationPolicy item : items) {
            views.add(toLegacyAmortizationPolicyView(item));
        }
        return views;
    }

    public static double sumLegacyAmortizationPolicyView(LegacyAmortizationPolicyView view) {
        double parsedBudget = Double.parseDouble(view.budgetText());
        double parsedAmount = Double.parseDouble(view.amount());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return parsedBudget + parsedAmount + parsedInterestRate;
    }
}
