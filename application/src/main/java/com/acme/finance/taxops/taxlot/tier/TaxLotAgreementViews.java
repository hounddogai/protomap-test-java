package com.acme.finance.taxops.taxlot.tier;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxLotAgreementViews {
    private TaxLotAgreementViews() {}

    public static TaxLotAgreementView toTaxLotAgreementView(TaxLotAgreement item) {
        return new TaxLotAgreementView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getStartsAt()),
                item.getInvoiceRef(),
                item.getReviewer(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxLotAgreementView> toTaxLotAgreementViews(List<TaxLotAgreement> items) {
        List<TaxLotAgreementView> views = new ArrayList<>();
        for (TaxLotAgreement item : items) {
            views.add(toTaxLotAgreementView(item));
        }
        return views;
    }

    public static double sumTaxLotAgreementView(TaxLotAgreementView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        return (double) parsedRevision + (double) parsedStartsAt;
    }
}
