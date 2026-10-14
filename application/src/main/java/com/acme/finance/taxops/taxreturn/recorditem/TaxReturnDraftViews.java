package com.acme.finance.taxops.taxreturn.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxReturnDraftViews {
    private TaxReturnDraftViews() {}

    public static TaxReturnDraftView toTaxReturnDraftView(TaxReturnDraft item) {
        return new TaxReturnDraftView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getSummary(), 64),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getOwnerId(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getUnit(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxReturnDraftView> toTaxReturnDraftViews(List<TaxReturnDraft> items) {
        List<TaxReturnDraftView> views = new ArrayList<>();
        for (TaxReturnDraft item : items) {
            views.add(toTaxReturnDraftView(item));
        }
        return views;
    }

    public static double sumTaxReturnDraftView(TaxReturnDraftView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return parsedAmount + parsedFloorValue + parsedInterestRate;
    }
}
