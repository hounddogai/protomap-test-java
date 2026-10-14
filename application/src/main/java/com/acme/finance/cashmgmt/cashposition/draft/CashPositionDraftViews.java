package com.acme.finance.cashmgmt.cashposition.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CashPositionDraftViews {
    private CashPositionDraftViews() {}

    public static CashPositionDraftView toCashPositionDraftView(CashPositionDraft item) {
        return new CashPositionDraftView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.isApproved()),
                Text.truncate(item.getRegion(), 120),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CashPositionDraftView> toCashPositionDraftViews(List<CashPositionDraft> items) {
        List<CashPositionDraftView> views = new ArrayList<>();
        for (CashPositionDraft item : items) {
            views.add(toCashPositionDraftView(item));
        }
        return views;
    }

    public static double sumCashPositionDraftView(CashPositionDraftView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        double parsedWeight = Double.parseDouble(view.weightText());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return (double) parsedTenorDays + parsedWeight + parsedTaxRate;
    }
}
