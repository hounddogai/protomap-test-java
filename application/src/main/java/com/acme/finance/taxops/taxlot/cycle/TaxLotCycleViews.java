package com.acme.finance.taxops.taxlot.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxLotCycleViews {
    private TaxLotCycleViews() {}

    public static TaxLotCycleView toTaxLotCycleView(TaxLotCycle item) {
        return new TaxLotCycleView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getPhone(),
                String.valueOf(item.isArchived()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxLotCycleView> toTaxLotCycleViews(List<TaxLotCycle> items) {
        List<TaxLotCycleView> views = new ArrayList<>();
        for (TaxLotCycle item : items) {
            views.add(toTaxLotCycleView(item));
        }
        return views;
    }

    public static double sumTaxLotCycleView(TaxLotCycleView view) {
        double parsedCeiling = Double.parseDouble(view.ceiling());
        double parsedRate = Double.parseDouble(view.rate());
        return parsedCeiling + parsedRate;
    }
}
