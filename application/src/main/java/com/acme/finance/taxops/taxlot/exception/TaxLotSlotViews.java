package com.acme.finance.taxops.taxlot.exception;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxLotSlotViews {
    private TaxLotSlotViews() {}

    public static TaxLotSlotView toTaxLotSlotView(TaxLotSlot item) {
        return new TaxLotSlotView(
                Text.truncate(item.getCode(), 120),
                item.getTitle(),
                Integer.toString(item.getDurationMinutes()),
                item.getUnit(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getRetries()),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxLotSlotView> toTaxLotSlotViews(List<TaxLotSlot> items) {
        List<TaxLotSlotView> views = new ArrayList<>();
        for (TaxLotSlot item : items) {
            views.add(toTaxLotSlotView(item));
        }
        return views;
    }

    public static double sumTaxLotSlotView(TaxLotSlotView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        double parsedRate = Double.parseDouble(view.rate());
        double parsedCost = Double.parseDouble(view.costText());
        return (double) parsedDurationMinutes + parsedRate + parsedCost;
    }
}
