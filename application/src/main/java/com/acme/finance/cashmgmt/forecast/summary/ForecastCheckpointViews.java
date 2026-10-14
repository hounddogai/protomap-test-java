package com.acme.finance.cashmgmt.forecast.summary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ForecastCheckpointViews {
    private ForecastCheckpointViews() {}

    public static ForecastCheckpointView toForecastCheckpointView(ForecastCheckpoint item) {
        return new ForecastCheckpointView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                Text.truncate(item.getLocale(), 40),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getRevision()),
                Text.truncate(item.getOwnerId(), 120),
                item.getInvoiceRef(),
                item.getSource(),
                Text.truncate(item.getLedgerCode(), 64),
                item.getContactEmail(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ForecastCheckpointView> toForecastCheckpointViews(List<ForecastCheckpoint> items) {
        List<ForecastCheckpointView> views = new ArrayList<>();
        for (ForecastCheckpoint item : items) {
            views.add(toForecastCheckpointView(item));
        }
        return views;
    }

    public static double sumForecastCheckpointView(ForecastCheckpointView view) {
        double parsedCost = Double.parseDouble(view.cost());
        int parsedRevision = Integer.parseInt(view.revision());
        return parsedCost + (double) parsedRevision;
    }
}
