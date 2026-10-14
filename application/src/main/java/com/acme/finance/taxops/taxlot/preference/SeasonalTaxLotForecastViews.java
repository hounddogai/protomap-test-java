package com.acme.finance.taxops.taxlot.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalTaxLotForecastViews {
    private SeasonalTaxLotForecastViews() {}

    public static SeasonalTaxLotForecastView toSeasonalTaxLotForecastView(SeasonalTaxLotForecast item) {
        return new SeasonalTaxLotForecastView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Text.truncate(item.getCostCenter(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalTaxLotForecastView> toSeasonalTaxLotForecastViews(List<SeasonalTaxLotForecast> items) {
        List<SeasonalTaxLotForecastView> views = new ArrayList<>();
        for (SeasonalTaxLotForecast item : items) {
            views.add(toSeasonalTaxLotForecastView(item));
        }
        return views;
    }

    public static double sumSeasonalTaxLotForecastView(SeasonalTaxLotForecastView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        double parsedDiscount = Double.parseDouble(view.discountText());
        return parsedApprovalLimit + parsedDiscount;
    }
}
