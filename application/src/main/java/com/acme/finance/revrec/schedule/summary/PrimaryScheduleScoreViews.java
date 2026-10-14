package com.acme.finance.revrec.schedule.summary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryScheduleScoreViews {
    private PrimaryScheduleScoreViews() {}

    public static PrimaryScheduleScoreView toPrimaryScheduleScoreView(PrimaryScheduleScore item) {
        return new PrimaryScheduleScoreView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getQuantity()),
                Text.truncate(item.getExternalRef(), 40),
                item.getCurrency(),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Text.truncate(item.getGlAccount(), 80),
                Text.truncate(item.getLabel(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryScheduleScoreView> toPrimaryScheduleScoreViews(List<PrimaryScheduleScore> items) {
        List<PrimaryScheduleScoreView> views = new ArrayList<>();
        for (PrimaryScheduleScore item : items) {
            views.add(toPrimaryScheduleScoreView(item));
        }
        return views;
    }

    public static double sumPrimaryScheduleScoreView(PrimaryScheduleScoreView view) {
        int parsedQuantity = Integer.parseInt(view.quantityText());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        double parsedBudget = Double.parseDouble(view.budgetText());
        return (double) parsedQuantity + (double) parsedWindowDays + parsedBudget;
    }
}
