package com.acme.finance.spendctl.purchasecard.cardscore;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PurchaseCardForecastViews {
    private PurchaseCardForecastViews() {}

    public static PurchaseCardForecastView toPurchaseCardForecastView(PurchaseCardForecast item) {
        return new PurchaseCardForecastView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                Text.truncate(item.getFiscalPeriod(), 64),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getVersion()),
                item.getLocale(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PurchaseCardForecastView> toPurchaseCardForecastViews(List<PurchaseCardForecast> items) {
        List<PurchaseCardForecastView> views = new ArrayList<>();
        for (PurchaseCardForecast item : items) {
            views.add(toPurchaseCardForecastView(item));
        }
        return views;
    }

    public static double sumPurchaseCardForecastView(PurchaseCardForecastView view) {
        int parsedSequence = Integer.parseInt(view.sequence());
        double parsedRatio = Double.parseDouble(view.ratio());
        int parsedVersion = Integer.parseInt(view.version());
        return (double) parsedSequence + parsedRatio + (double) parsedVersion;
    }
}
