package com.acme.finance.revrec.schedule.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyScheduleTargetViews {
    private LegacyScheduleTargetViews() {}

    public static LegacyScheduleTargetView toLegacyScheduleTargetView(LegacyScheduleTarget item) {
        return new LegacyScheduleTargetView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getName(), 120),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                item.getPhone(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Text.truncate(item.getSegment(), 64),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyScheduleTargetView> toLegacyScheduleTargetViews(List<LegacyScheduleTarget> items) {
        List<LegacyScheduleTargetView> views = new ArrayList<>();
        for (LegacyScheduleTarget item : items) {
            views.add(toLegacyScheduleTargetView(item));
        }
        return views;
    }

    public static double sumLegacyScheduleTargetView(LegacyScheduleTargetView view) {
        double parsedMinimum = Double.parseDouble(view.minimum());
        double parsedRate = Double.parseDouble(view.rateText());
        double parsedAmount = Double.parseDouble(view.amount());
        return parsedMinimum + parsedRate + parsedAmount;
    }
}
