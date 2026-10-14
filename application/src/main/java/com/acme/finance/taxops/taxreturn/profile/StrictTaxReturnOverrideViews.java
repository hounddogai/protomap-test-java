package com.acme.finance.taxops.taxreturn.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictTaxReturnOverrideViews {
    private StrictTaxReturnOverrideViews() {}

    public static StrictTaxReturnOverrideView toStrictTaxReturnOverrideView(StrictTaxReturnOverride item) {
        return new StrictTaxReturnOverrideView(
                item.getCode(),
                item.getLabel(),
                Text.truncate(item.getEntityCode(), 80),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Text.truncate(item.getCategory(), 64),
                Text.truncate(item.getLocale(), 120),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getDescription(),
                item.getSummary(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictTaxReturnOverrideView> toStrictTaxReturnOverrideViews(List<StrictTaxReturnOverride> items) {
        List<StrictTaxReturnOverrideView> views = new ArrayList<>();
        for (StrictTaxReturnOverride item : items) {
            views.add(toStrictTaxReturnOverrideView(item));
        }
        return views;
    }

    public static double sumStrictTaxReturnOverrideView(StrictTaxReturnOverrideView view) {
        double parsedRate = Double.parseDouble(view.rate());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        double parsedRatio = Double.parseDouble(view.ratio());
        return parsedRate + parsedTaxRate + parsedRatio;
    }
}
