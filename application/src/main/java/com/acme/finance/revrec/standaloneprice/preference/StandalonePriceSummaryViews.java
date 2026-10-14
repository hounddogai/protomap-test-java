package com.acme.finance.revrec.standaloneprice.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StandalonePriceSummaryViews {
    private StandalonePriceSummaryViews() {}

    public static StandalonePriceSummaryView toStandalonePriceSummaryView(StandalonePriceSummary item) {
        return new StandalonePriceSummaryView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StandalonePriceSummaryView> toStandalonePriceSummaryViews(List<StandalonePriceSummary> items) {
        List<StandalonePriceSummaryView> views = new ArrayList<>();
        for (StandalonePriceSummary item : items) {
            views.add(toStandalonePriceSummaryView(item));
        }
        return views;
    }

    public static double sumStandalonePriceSummaryView(StandalonePriceSummaryView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return (double) parsedWindowDays + (double) parsedUpdatedAt;
    }
}
