package com.acme.finance.fpna.driver.summary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingDriverSummaryViews {
    private PendingDriverSummaryViews() {}

    public static PendingDriverSummaryView toPendingDriverSummaryView(PendingDriverSummary item) {
        return new PendingDriverSummaryView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getName(), 80),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getCurrency(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingDriverSummaryView> toPendingDriverSummaryViews(List<PendingDriverSummary> items) {
        List<PendingDriverSummaryView> views = new ArrayList<>();
        for (PendingDriverSummary item : items) {
            views.add(toPendingDriverSummaryView(item));
        }
        return views;
    }

    public static double sumPendingDriverSummaryView(PendingDriverSummaryView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        double parsedRate = Double.parseDouble(view.rate());
        return (double) parsedGraceDays + parsedRate;
    }
}
