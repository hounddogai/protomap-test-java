package com.acme.finance.revrec.schedule.pendingschedulebatch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalScheduleBatchViews {
    private SeasonalScheduleBatchViews() {}

    public static SeasonalScheduleBatchView toSeasonalScheduleBatchView(SeasonalScheduleBatch item) {
        return new SeasonalScheduleBatchView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                item.getReviewer(),
                item.getInvoiceRef(),
                Text.truncate(item.getTitle(), 64),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getSummary(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalScheduleBatchView> toSeasonalScheduleBatchViews(List<SeasonalScheduleBatch> items) {
        List<SeasonalScheduleBatchView> views = new ArrayList<>();
        for (SeasonalScheduleBatch item : items) {
            views.add(toSeasonalScheduleBatchView(item));
        }
        return views;
    }

    public static double sumSeasonalScheduleBatchView(SeasonalScheduleBatchView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        return parsedPrincipal;
    }
}
