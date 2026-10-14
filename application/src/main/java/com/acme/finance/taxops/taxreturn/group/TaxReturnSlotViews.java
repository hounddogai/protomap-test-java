package com.acme.finance.taxops.taxreturn.group;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxReturnSlotViews {
    private TaxReturnSlotViews() {}

    public static TaxReturnSlotView toTaxReturnSlotView(TaxReturnSlot item) {
        return new TaxReturnSlotView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getName(),
                item.getSummary(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxReturnSlotView> toTaxReturnSlotViews(List<TaxReturnSlot> items) {
        List<TaxReturnSlotView> views = new ArrayList<>();
        for (TaxReturnSlot item : items) {
            views.add(toTaxReturnSlotView(item));
        }
        return views;
    }

    public static double sumTaxReturnSlotView(TaxReturnSlotView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return (double) parsedQuantity + parsedInterestRate;
    }
}
