package com.acme.finance.revrec.contract.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyContractForecastViews {
    private LegacyContractForecastViews() {}

    public static LegacyContractForecastView toLegacyContractForecastView(LegacyContractForecast item) {
        return new LegacyContractForecastView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getChecksum(), 64),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyContractForecastView> toLegacyContractForecastViews(List<LegacyContractForecast> items) {
        List<LegacyContractForecastView> views = new ArrayList<>();
        for (LegacyContractForecast item : items) {
            views.add(toLegacyContractForecastView(item));
        }
        return views;
    }

    public static double sumLegacyContractForecastView(LegacyContractForecastView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        double parsedMaximum = Double.parseDouble(view.maximum());
        return (double) parsedAttempts + parsedMaximum;
    }
}
