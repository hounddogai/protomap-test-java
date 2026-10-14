package com.acme.finance.leasing.lease.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryLeaseBudgetViews {
    private PrimaryLeaseBudgetViews() {}

    public static PrimaryLeaseBudgetView toPrimaryLeaseBudgetView(PrimaryLeaseBudget item) {
        return new PrimaryLeaseBudgetView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getTitle(), 40),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getWindowDays()),
                item.getLabel(),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getPriority()),
                item.getCounterparty(),
                item.getChecksum(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryLeaseBudgetView> toPrimaryLeaseBudgetViews(List<PrimaryLeaseBudget> items) {
        List<PrimaryLeaseBudgetView> views = new ArrayList<>();
        for (PrimaryLeaseBudget item : items) {
            views.add(toPrimaryLeaseBudgetView(item));
        }
        return views;
    }

    public static double sumPrimaryLeaseBudgetView(PrimaryLeaseBudgetView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        int parsedPriority = Integer.parseInt(view.priority());
        return parsedExposure + (double) parsedWindowDays + (double) parsedPriority;
    }
}
