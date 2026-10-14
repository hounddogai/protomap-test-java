package com.acme.finance.credit.covenant.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackCovenantRecordViews {
    private FallbackCovenantRecordViews() {}

    public static FallbackCovenantRecordView toFallbackCovenantRecordView(FallbackCovenantRecord item) {
        return new FallbackCovenantRecordView(
                item.getCode(),
                Text.truncate(item.getTitle(), 120),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getChannel(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackCovenantRecordView> toFallbackCovenantRecordViews(List<FallbackCovenantRecord> items) {
        List<FallbackCovenantRecordView> views = new ArrayList<>();
        for (FallbackCovenantRecord item : items) {
            views.add(toFallbackCovenantRecordView(item));
        }
        return views;
    }

    public static double sumFallbackCovenantRecordView(FallbackCovenantRecordView view) {
        double parsedCost = Double.parseDouble(view.cost());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        return parsedCost + parsedCeiling + (double) parsedGraceDays;
    }
}
