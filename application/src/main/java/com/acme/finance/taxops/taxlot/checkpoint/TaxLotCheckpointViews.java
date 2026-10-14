package com.acme.finance.taxops.taxlot.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxLotCheckpointViews {
    private TaxLotCheckpointViews() {}

    public static TaxLotCheckpointView toTaxLotCheckpointView(TaxLotCheckpoint item) {
        return new TaxLotCheckpointView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getLabel(),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxLotCheckpointView> toTaxLotCheckpointViews(List<TaxLotCheckpoint> items) {
        List<TaxLotCheckpointView> views = new ArrayList<>();
        for (TaxLotCheckpoint item : items) {
            views.add(toTaxLotCheckpointView(item));
        }
        return views;
    }

    public static double sumTaxLotCheckpointView(TaxLotCheckpointView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        int parsedVersion = Integer.parseInt(view.version());
        double parsedDiscount = Double.parseDouble(view.discount());
        return parsedTaxRate + (double) parsedVersion + parsedDiscount;
    }
}
