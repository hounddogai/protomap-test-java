package com.acme.finance.leasing.renewal.tier;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RenewalAgreementViews {
    private RenewalAgreementViews() {}

    public static RenewalAgreementView toRenewalAgreementView(RenewalAgreement item) {
        return new RenewalAgreementView(
                item.getCode(),
                item.getName(),
                item.getCounterparty(),
                item.getTimezone(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getRetries()),
                item.getPhone(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                item.getUnit(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RenewalAgreementView> toRenewalAgreementViews(List<RenewalAgreement> items) {
        List<RenewalAgreementView> views = new ArrayList<>();
        for (RenewalAgreement item : items) {
            views.add(toRenewalAgreementView(item));
        }
        return views;
    }

    public static double sumRenewalAgreementView(RenewalAgreementView view) {
        double parsedRate = Double.parseDouble(view.rate());
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedMaximum = Double.parseDouble(view.maximumText());
        return parsedRate + (double) parsedRetries + parsedMaximum;
    }
}
