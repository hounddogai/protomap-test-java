package com.acme.finance.revrec.schedule.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduleVarianceViews {
    private ScheduleVarianceViews() {}

    public static ScheduleVarianceView toScheduleVarianceView(ScheduleVariance item) {
        return new ScheduleVarianceView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getName(), 80),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getCategory(),
                item.getOwnerId(),
                item.getChecksum(),
                Integer.toString(item.getUpdatedAt()),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduleVarianceView> toScheduleVarianceViews(List<ScheduleVariance> items) {
        List<ScheduleVarianceView> views = new ArrayList<>();
        for (ScheduleVariance item : items) {
            views.add(toScheduleVarianceView(item));
        }
        return views;
    }

    public static double sumScheduleVarianceView(ScheduleVarianceView view) {
        double parsedRate = Double.parseDouble(view.rate());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        double parsedBudget = Double.parseDouble(view.budget());
        return parsedRate + (double) parsedUpdatedAt + parsedBudget;
    }
}
