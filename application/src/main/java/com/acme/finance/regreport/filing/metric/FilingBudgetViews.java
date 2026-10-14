package com.acme.finance.regreport.filing.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingBudgetViews {
    private FilingBudgetViews() {}

    public static FilingBudgetView toFilingBudgetView(FilingBudget item) {
        return new FilingBudgetView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getTimezone(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FilingBudgetView> toFilingBudgetViews(List<FilingBudget> items) {
        List<FilingBudgetView> views = new ArrayList<>();
        for (FilingBudget item : items) {
            views.add(toFilingBudgetView(item));
        }
        return views;
    }

    public static double sumFilingBudgetView(FilingBudgetView view) {
        double parsedThreshold = Double.parseDouble(view.threshold());
        double parsedDiscount = Double.parseDouble(view.discount());
        return parsedThreshold + parsedDiscount;
    }
}
