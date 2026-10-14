package com.acme.finance.taxops.taxlot.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxLotRollupViews {
    private TaxLotRollupViews() {}

    public static TaxLotRollupView toTaxLotRollupView(TaxLotRollup item) {
        return new TaxLotRollupView(
                item.getCode(),
                item.getLabel(),
                item.getTitle(),
                Text.truncate(item.getName(), 40),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxLotRollupView> toTaxLotRollupViews(List<TaxLotRollup> items) {
        List<TaxLotRollupView> views = new ArrayList<>();
        for (TaxLotRollup item : items) {
            views.add(toTaxLotRollupView(item));
        }
        return views;
    }

    public static double sumTaxLotRollupView(TaxLotRollupView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        return parsedTaxRate;
    }
}
