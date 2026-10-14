package com.acme.finance.revrec.performanceobligation.mapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalPerformanceObligationAgreementViews {
    private GlobalPerformanceObligationAgreementViews() {}

    public static GlobalPerformanceObligationAgreementView toGlobalPerformanceObligationAgreementView(GlobalPerformanceObligationAgreement item) {
        return new GlobalPerformanceObligationAgreementView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getAttempts()),
                item.getSource(),
                String.valueOf(item.isApproved()),
                Text.truncate(item.getOwnerId(), 64),
                Text.truncate(item.getDescription(), 40),
                item.getLocale(),
                Integer.toString(item.getRevision()),
                item.getInvoiceRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalPerformanceObligationAgreementView> toGlobalPerformanceObligationAgreementViews(List<GlobalPerformanceObligationAgreement> items) {
        List<GlobalPerformanceObligationAgreementView> views = new ArrayList<>();
        for (GlobalPerformanceObligationAgreement item : items) {
            views.add(toGlobalPerformanceObligationAgreementView(item));
        }
        return views;
    }

    public static double sumGlobalPerformanceObligationAgreementView(GlobalPerformanceObligationAgreementView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        int parsedRevision = Integer.parseInt(view.revision());
        return (double) parsedAttempts + (double) parsedRevision;
    }
}
