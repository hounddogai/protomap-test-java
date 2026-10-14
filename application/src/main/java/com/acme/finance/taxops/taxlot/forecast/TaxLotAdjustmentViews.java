package com.acme.finance.taxops.taxlot.forecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxLotAdjustmentViews {
    private TaxLotAdjustmentViews() {}

    public static TaxLotAdjustmentView toTaxLotAdjustmentView(TaxLotAdjustment item) {
        return new TaxLotAdjustmentView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getCategory(),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxLotAdjustmentView> toTaxLotAdjustmentViews(List<TaxLotAdjustment> items) {
        List<TaxLotAdjustmentView> views = new ArrayList<>();
        for (TaxLotAdjustment item : items) {
            views.add(toTaxLotAdjustmentView(item));
        }
        return views;
    }

    public static double sumTaxLotAdjustmentView(TaxLotAdjustmentView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        return parsedFxRate + (double) parsedValueDate;
    }
}
