package com.acme.finance.taxops.taxreturn.returngroup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedTaxReturnSlotViews {
    private CappedTaxReturnSlotViews() {}

    public static CappedTaxReturnSlotView toCappedTaxReturnSlotView(CappedTaxReturnSlot item) {
        return new CappedTaxReturnSlotView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                Integer.toString(item.getWindowDays()),
                Text.truncate(item.getLedgerCode(), 64),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedTaxReturnSlotView> toCappedTaxReturnSlotViews(List<CappedTaxReturnSlot> items) {
        List<CappedTaxReturnSlotView> views = new ArrayList<>();
        for (CappedTaxReturnSlot item : items) {
            views.add(toCappedTaxReturnSlotView(item));
        }
        return views;
    }

    public static double sumCappedTaxReturnSlotView(CappedTaxReturnSlotView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDaysText());
        double parsedRate = Double.parseDouble(view.rate());
        double parsedMaximum = Double.parseDouble(view.maximumText());
        return (double) parsedWindowDays + parsedRate + parsedMaximum;
    }
}
