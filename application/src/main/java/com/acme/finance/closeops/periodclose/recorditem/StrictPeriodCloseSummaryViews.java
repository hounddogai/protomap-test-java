package com.acme.finance.closeops.periodclose.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictPeriodCloseSummaryViews {
    private StrictPeriodCloseSummaryViews() {}

    public static StrictPeriodCloseSummaryView toStrictPeriodCloseSummaryView(StrictPeriodCloseSummary item) {
        return new StrictPeriodCloseSummaryView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                item.getContactEmail(),
                item.getOwnerId(),
                Text.truncate(item.getUnit(), 40),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.isArchived()),
                item.getChecksum(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictPeriodCloseSummaryView> toStrictPeriodCloseSummaryViews(List<StrictPeriodCloseSummary> items) {
        List<StrictPeriodCloseSummaryView> views = new ArrayList<>();
        for (StrictPeriodCloseSummary item : items) {
            views.add(toStrictPeriodCloseSummaryView(item));
        }
        return views;
    }

    public static double sumStrictPeriodCloseSummaryView(StrictPeriodCloseSummaryView view) {
        double parsedRate = Double.parseDouble(view.rate());
        return parsedRate;
    }
}
