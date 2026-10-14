package com.acme.finance.revrec.performanceobligation.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingPerformanceObligationAgreementViews {
    private PendingPerformanceObligationAgreementViews() {}

    public static PendingPerformanceObligationAgreementView toPendingPerformanceObligationAgreementView(PendingPerformanceObligationAgreement item) {
        return new PendingPerformanceObligationAgreementView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getSource(),
                item.getExternalRef(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                item.getCostCenter(),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getWindowDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingPerformanceObligationAgreementView> toPendingPerformanceObligationAgreementViews(List<PendingPerformanceObligationAgreement> items) {
        List<PendingPerformanceObligationAgreementView> views = new ArrayList<>();
        for (PendingPerformanceObligationAgreement item : items) {
            views.add(toPendingPerformanceObligationAgreementView(item));
        }
        return views;
    }

    public static double sumPendingPerformanceObligationAgreementView(PendingPerformanceObligationAgreementView view) {
        double parsedRatio = Double.parseDouble(view.ratioText());
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedMaximum = Double.parseDouble(view.maximum());
        return parsedRatio + parsedExposure + parsedMaximum;
    }
}
