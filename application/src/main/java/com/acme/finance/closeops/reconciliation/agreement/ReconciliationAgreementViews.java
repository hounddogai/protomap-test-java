package com.acme.finance.closeops.reconciliation.agreement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReconciliationAgreementViews {
    private ReconciliationAgreementViews() {}

    public static ReconciliationAgreementView toReconciliationAgreementView(ReconciliationAgreement item) {
        return new ReconciliationAgreementView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReconciliationAgreementView> toReconciliationAgreementViews(List<ReconciliationAgreement> items) {
        List<ReconciliationAgreementView> views = new ArrayList<>();
        for (ReconciliationAgreement item : items) {
            views.add(toReconciliationAgreementView(item));
        }
        return views;
    }

    public static double sumReconciliationAgreementView(ReconciliationAgreementView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        double parsedMinimum = Double.parseDouble(view.minimum());
        return parsedInterestRate + (double) parsedDurationMinutes + parsedMinimum;
    }
}
