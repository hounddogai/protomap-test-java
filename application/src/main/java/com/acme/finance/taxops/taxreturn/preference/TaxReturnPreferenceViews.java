package com.acme.finance.taxops.taxreturn.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxReturnPreferenceViews {
    private TaxReturnPreferenceViews() {}

    public static TaxReturnPreferenceView toTaxReturnPreferenceView(TaxReturnPreference item) {
        return new TaxReturnPreferenceView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getEndsAt()),
                item.getChannel(),
                Text.truncate(item.getUnit(), 40),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxReturnPreferenceView> toTaxReturnPreferenceViews(List<TaxReturnPreference> items) {
        List<TaxReturnPreferenceView> views = new ArrayList<>();
        for (TaxReturnPreference item : items) {
            views.add(toTaxReturnPreferenceView(item));
        }
        return views;
    }

    public static double sumTaxReturnPreferenceView(TaxReturnPreferenceView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAtText());
        double parsedFxRate = Double.parseDouble(view.fxRateText());
        return (double) parsedEndsAt + parsedFxRate;
    }
}
