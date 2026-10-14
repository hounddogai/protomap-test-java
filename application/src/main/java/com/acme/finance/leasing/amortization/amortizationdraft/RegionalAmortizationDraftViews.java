package com.acme.finance.leasing.amortization.amortizationdraft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalAmortizationDraftViews {
    private RegionalAmortizationDraftViews() {}

    public static RegionalAmortizationDraftView toRegionalAmortizationDraftView(RegionalAmortizationDraft item) {
        return new RegionalAmortizationDraftView(
                Text.truncate(item.getCode(), 120),
                item.getTitle(),
                item.getGlAccount(),
                Text.truncate(item.getSegment(), 80),
                item.getCostCenter(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalAmortizationDraftView> toRegionalAmortizationDraftViews(List<RegionalAmortizationDraft> items) {
        List<RegionalAmortizationDraftView> views = new ArrayList<>();
        for (RegionalAmortizationDraft item : items) {
            views.add(toRegionalAmortizationDraftView(item));
        }
        return views;
    }

    public static double sumRegionalAmortizationDraftView(RegionalAmortizationDraftView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        int parsedRevision = Integer.parseInt(view.revision());
        return parsedTaxRate + (double) parsedBookingDate + (double) parsedRevision;
    }
}
