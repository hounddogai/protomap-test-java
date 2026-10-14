package com.acme.finance.taxops.taxreturn.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalTaxReturnTemplateViews {
    private SeasonalTaxReturnTemplateViews() {}

    public static SeasonalTaxReturnTemplateView toSeasonalTaxReturnTemplateView(SeasonalTaxReturnTemplate item) {
        return new SeasonalTaxReturnTemplateView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getRegion(), 40),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                item.getExternalRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalTaxReturnTemplateView> toSeasonalTaxReturnTemplateViews(List<SeasonalTaxReturnTemplate> items) {
        List<SeasonalTaxReturnTemplateView> views = new ArrayList<>();
        for (SeasonalTaxReturnTemplate item : items) {
            views.add(toSeasonalTaxReturnTemplateView(item));
        }
        return views;
    }

    public static double sumSeasonalTaxReturnTemplateView(SeasonalTaxReturnTemplateView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return parsedFloorValue;
    }
}
