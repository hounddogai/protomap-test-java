package com.acme.finance.taxops.taxreturn.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxReturnScoreViews {
    private TaxReturnScoreViews() {}

    public static TaxReturnScoreView toTaxReturnScoreView(TaxReturnScore item) {
        return new TaxReturnScoreView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                item.getRegion(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxReturnScoreView> toTaxReturnScoreViews(List<TaxReturnScore> items) {
        List<TaxReturnScoreView> views = new ArrayList<>();
        for (TaxReturnScore item : items) {
            views.add(toTaxReturnScoreView(item));
        }
        return views;
    }

    public static double sumTaxReturnScoreView(TaxReturnScoreView view) {
        double parsedThreshold = Double.parseDouble(view.thresholdText());
        double parsedMargin = Double.parseDouble(view.margin());
        return parsedThreshold + parsedMargin;
    }
}
