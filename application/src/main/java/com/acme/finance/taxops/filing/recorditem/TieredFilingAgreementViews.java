package com.acme.finance.taxops.filing.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredFilingAgreementViews {
    private TieredFilingAgreementViews() {}

    public static TieredFilingAgreementView toTieredFilingAgreementView(TieredFilingAgreement item) {
        return new TieredFilingAgreementView(
                item.getCode(),
                item.getName(),
                item.getTimezone(),
                Text.truncate(item.getInvoiceRef(), 40),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredFilingAgreementView> toTieredFilingAgreementViews(List<TieredFilingAgreement> items) {
        List<TieredFilingAgreementView> views = new ArrayList<>();
        for (TieredFilingAgreement item : items) {
            views.add(toTieredFilingAgreementView(item));
        }
        return views;
    }

    public static double sumTieredFilingAgreementView(TieredFilingAgreementView view) {
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        return (double) parsedValueDate;
    }
}
