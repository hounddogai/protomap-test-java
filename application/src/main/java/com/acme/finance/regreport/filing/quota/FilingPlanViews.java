package com.acme.finance.regreport.filing.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingPlanViews {
    private FilingPlanViews() {}

    public static FilingPlanView toFilingPlanView(FilingPlan item) {
        return new FilingPlanView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.isPinned()),
                Text.truncate(item.getName(), 40),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FilingPlanView> toFilingPlanViews(List<FilingPlan> items) {
        List<FilingPlanView> views = new ArrayList<>();
        for (FilingPlan item : items) {
            views.add(toFilingPlanView(item));
        }
        return views;
    }

    public static double sumFilingPlanView(FilingPlanView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        double parsedAmount = Double.parseDouble(view.amount());
        return (double) parsedAttempts + parsedAmount;
    }
}
