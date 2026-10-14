package com.acme.finance.leasing.paymentschedule.manifest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackPaymentScheduleManifestViews {
    private FallbackPaymentScheduleManifestViews() {}

    public static FallbackPaymentScheduleManifestView toFallbackPaymentScheduleManifestView(FallbackPaymentScheduleManifest item) {
        return new FallbackPaymentScheduleManifestView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getExternalRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackPaymentScheduleManifestView> toFallbackPaymentScheduleManifestViews(List<FallbackPaymentScheduleManifest> items) {
        List<FallbackPaymentScheduleManifestView> views = new ArrayList<>();
        for (FallbackPaymentScheduleManifest item : items) {
            views.add(toFallbackPaymentScheduleManifestView(item));
        }
        return views;
    }

    public static double sumFallbackPaymentScheduleManifestView(FallbackPaymentScheduleManifestView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return parsedPrincipal + parsedInterestRate;
    }
}
