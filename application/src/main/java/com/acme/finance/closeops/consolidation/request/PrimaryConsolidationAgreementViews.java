package com.acme.finance.closeops.consolidation.request;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryConsolidationAgreementViews {
    private PrimaryConsolidationAgreementViews() {}

    public static PrimaryConsolidationAgreementView toPrimaryConsolidationAgreementView(PrimaryConsolidationAgreement item) {
        return new PrimaryConsolidationAgreementView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getSource(),
                String.valueOf(item.isApproved()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryConsolidationAgreementView> toPrimaryConsolidationAgreementViews(List<PrimaryConsolidationAgreement> items) {
        List<PrimaryConsolidationAgreementView> views = new ArrayList<>();
        for (PrimaryConsolidationAgreement item : items) {
            views.add(toPrimaryConsolidationAgreementView(item));
        }
        return views;
    }

    public static double sumPrimaryConsolidationAgreementView(PrimaryConsolidationAgreementView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        return (double) parsedRetries + parsedTaxRate;
    }
}
