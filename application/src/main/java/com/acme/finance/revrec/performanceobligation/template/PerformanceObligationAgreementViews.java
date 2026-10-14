package com.acme.finance.revrec.performanceobligation.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PerformanceObligationAgreementViews {
    private PerformanceObligationAgreementViews() {}

    public static PerformanceObligationAgreementView toPerformanceObligationAgreementView(PerformanceObligationAgreement item) {
        return new PerformanceObligationAgreementView(
                item.getCode(),
                item.getLabel(),
                Text.truncate(item.getOwnerId(), 40),
                item.getNotes(),
                item.getLocale(),
                item.getEntityCode(),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PerformanceObligationAgreementView> toPerformanceObligationAgreementViews(List<PerformanceObligationAgreement> items) {
        List<PerformanceObligationAgreementView> views = new ArrayList<>();
        for (PerformanceObligationAgreement item : items) {
            views.add(toPerformanceObligationAgreementView(item));
        }
        return views;
    }

    public static double sumPerformanceObligationAgreementView(PerformanceObligationAgreementView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        return (double) parsedAttempts;
    }
}
