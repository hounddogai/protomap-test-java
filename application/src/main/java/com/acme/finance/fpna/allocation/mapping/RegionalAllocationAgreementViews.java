package com.acme.finance.fpna.allocation.mapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalAllocationAgreementViews {
    private RegionalAllocationAgreementViews() {}

    public static RegionalAllocationAgreementView toRegionalAllocationAgreementView(RegionalAllocationAgreement item) {
        return new RegionalAllocationAgreementView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                Text.truncate(item.getInvoiceRef(), 120),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getAttempts()),
                item.getSource(),
                Text.truncate(item.getSegment(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalAllocationAgreementView> toRegionalAllocationAgreementViews(List<RegionalAllocationAgreement> items) {
        List<RegionalAllocationAgreementView> views = new ArrayList<>();
        for (RegionalAllocationAgreement item : items) {
            views.add(toRegionalAllocationAgreementView(item));
        }
        return views;
    }

    public static double sumRegionalAllocationAgreementView(RegionalAllocationAgreementView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        int parsedAttempts = Integer.parseInt(view.attempts());
        return parsedTaxRate + (double) parsedAttempts;
    }
}
