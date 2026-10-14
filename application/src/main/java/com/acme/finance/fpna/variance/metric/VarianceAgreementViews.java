package com.acme.finance.fpna.variance.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VarianceAgreementViews {
    private VarianceAgreementViews() {}

    public static VarianceAgreementView toVarianceAgreementView(VarianceAgreement item) {
        return new VarianceAgreementView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                item.getContactEmail(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getPriority()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<VarianceAgreementView> toVarianceAgreementViews(List<VarianceAgreement> items) {
        List<VarianceAgreementView> views = new ArrayList<>();
        for (VarianceAgreement item : items) {
            views.add(toVarianceAgreementView(item));
        }
        return views;
    }

    public static double sumVarianceAgreementView(VarianceAgreementView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        int parsedRetries = Integer.parseInt(view.retries());
        return (double) parsedTenorDays + (double) parsedDurationMinutes + (double) parsedRetries;
    }
}
