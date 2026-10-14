package com.acme.finance.closeops.periodclose.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PeriodCloseWindowViews {
    private PeriodCloseWindowViews() {}

    public static PeriodCloseWindowView toPeriodCloseWindowView(PeriodCloseWindow item) {
        return new PeriodCloseWindowView(
                item.getCode(),
                Text.truncate(item.getName(), 120),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PeriodCloseWindowView> toPeriodCloseWindowViews(List<PeriodCloseWindow> items) {
        List<PeriodCloseWindowView> views = new ArrayList<>();
        for (PeriodCloseWindow item : items) {
            views.add(toPeriodCloseWindowView(item));
        }
        return views;
    }

    public static double sumPeriodCloseWindowView(PeriodCloseWindowView view) {
        double parsedMaximum = Double.parseDouble(view.maximum());
        double parsedScore = Double.parseDouble(view.score());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        return parsedMaximum + parsedScore + parsedApprovalLimit;
    }
}
