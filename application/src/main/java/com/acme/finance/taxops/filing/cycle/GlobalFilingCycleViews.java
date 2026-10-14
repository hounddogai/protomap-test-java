package com.acme.finance.taxops.filing.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalFilingCycleViews {
    private GlobalFilingCycleViews() {}

    public static GlobalFilingCycleView toGlobalFilingCycleView(GlobalFilingCycle item) {
        return new GlobalFilingCycleView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getTimezone(),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalFilingCycleView> toGlobalFilingCycleViews(List<GlobalFilingCycle> items) {
        List<GlobalFilingCycleView> views = new ArrayList<>();
        for (GlobalFilingCycle item : items) {
            views.add(toGlobalFilingCycleView(item));
        }
        return views;
    }

    public static double sumGlobalFilingCycleView(GlobalFilingCycleView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        int parsedAttempts = Integer.parseInt(view.attempts());
        return parsedInterestRate + (double) parsedCreatedAt + (double) parsedAttempts;
    }
}
