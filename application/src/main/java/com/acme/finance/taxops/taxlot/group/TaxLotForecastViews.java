package com.acme.finance.taxops.taxlot.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxLotForecastViews {
    private TaxLotForecastViews() {}

    public static TaxLotForecastView toTaxLotForecastView(TaxLotForecast item) {
        return new TaxLotForecastView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                Text.truncate(item.getContactEmail(), 120),
                Text.truncate(item.getCounterparty(), 40),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getSource(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxLotForecastView> toTaxLotForecastViews(List<TaxLotForecast> items) {
        List<TaxLotForecastView> views = new ArrayList<>();
        for (TaxLotForecast item : items) {
            views.add(toTaxLotForecastView(item));
        }
        return views;
    }

    public static double sumTaxLotForecastView(TaxLotForecastView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        return parsedAmount;
    }
}
