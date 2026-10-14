package com.acme.finance.closeops.accrual.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AccrualAgreementViews {
    private AccrualAgreementViews() {}

    public static AccrualAgreementView toAccrualAgreementView(AccrualAgreement item) {
        return new AccrualAgreementView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getDurationMinutes()),
                Text.truncate(item.getLabel(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AccrualAgreementView> toAccrualAgreementViews(List<AccrualAgreement> items) {
        List<AccrualAgreementView> views = new ArrayList<>();
        for (AccrualAgreement item : items) {
            views.add(toAccrualAgreementView(item));
        }
        return views;
    }

    public static double sumAccrualAgreementView(AccrualAgreementView view) {
        double parsedBudget = Double.parseDouble(view.budgetText());
        double parsedCost = Double.parseDouble(view.costText());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        return parsedBudget + parsedCost + (double) parsedDurationMinutes;
    }
}
