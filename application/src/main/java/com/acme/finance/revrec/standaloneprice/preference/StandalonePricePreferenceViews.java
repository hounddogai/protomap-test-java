package com.acme.finance.revrec.standaloneprice.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StandalonePricePreferenceViews {
    private StandalonePricePreferenceViews() {}

    public static StandalonePricePreferenceView toStandalonePricePreferenceView(StandalonePricePreference item) {
        return new StandalonePricePreferenceView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getCounterparty(), 80),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getSegment(),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                item.getChannel(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StandalonePricePreferenceView> toStandalonePricePreferenceViews(List<StandalonePricePreference> items) {
        List<StandalonePricePreferenceView> views = new ArrayList<>();
        for (StandalonePricePreference item : items) {
            views.add(toStandalonePricePreferenceView(item));
        }
        return views;
    }

    public static double sumStandalonePricePreferenceView(StandalonePricePreferenceView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        int parsedRevision = Integer.parseInt(view.revision());
        double parsedPrincipal = Double.parseDouble(view.principal());
        return parsedTaxRate + (double) parsedRevision + parsedPrincipal;
    }
}
