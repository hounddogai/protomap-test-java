package com.acme.finance.taxops.taxreturn.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictTaxReturnPreferenceViews {
    private StrictTaxReturnPreferenceViews() {}

    public static StrictTaxReturnPreferenceView toStrictTaxReturnPreferenceView(StrictTaxReturnPreference item) {
        return new StrictTaxReturnPreferenceView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getCategory(), 40),
                Text.truncate(item.getOwnerId(), 64),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictTaxReturnPreferenceView> toStrictTaxReturnPreferenceViews(List<StrictTaxReturnPreference> items) {
        List<StrictTaxReturnPreferenceView> views = new ArrayList<>();
        for (StrictTaxReturnPreference item : items) {
            views.add(toStrictTaxReturnPreferenceView(item));
        }
        return views;
    }

    public static double sumStrictTaxReturnPreferenceView(StrictTaxReturnPreferenceView view) {
        double parsedAmount = Double.parseDouble(view.amountText());
        int parsedQuantity = Integer.parseInt(view.quantityText());
        double parsedPrincipal = Double.parseDouble(view.principal());
        return parsedAmount + (double) parsedQuantity + parsedPrincipal;
    }
}
