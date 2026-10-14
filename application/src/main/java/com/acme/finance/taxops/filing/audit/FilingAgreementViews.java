package com.acme.finance.taxops.filing.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingAgreementViews {
    private FilingAgreementViews() {}

    public static FilingAgreementView toFilingAgreementView(FilingAgreement item) {
        return new FilingAgreementView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.isApproved()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FilingAgreementView> toFilingAgreementViews(List<FilingAgreement> items) {
        List<FilingAgreementView> views = new ArrayList<>();
        for (FilingAgreement item : items) {
            views.add(toFilingAgreementView(item));
        }
        return views;
    }

    public static double sumFilingAgreementView(FilingAgreementView view) {
        double parsedDiscount = Double.parseDouble(view.discount());
        return parsedDiscount;
    }
}
