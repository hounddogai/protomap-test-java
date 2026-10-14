package com.acme.finance.revrec.schedule.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduleTierViews {
    private ScheduleTierViews() {}

    public static ScheduleTierView toScheduleTierView(ScheduleTier item) {
        return new ScheduleTierView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getName(), 64),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Text.truncate(item.getCostCenter(), 40),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getEntityCode(),
                Integer.toString(item.getGraceDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduleTierView> toScheduleTierViews(List<ScheduleTier> items) {
        List<ScheduleTierView> views = new ArrayList<>();
        for (ScheduleTier item : items) {
            views.add(toScheduleTierView(item));
        }
        return views;
    }

    public static double sumScheduleTierView(ScheduleTierView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        double parsedRate = Double.parseDouble(view.rate());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return parsedMargin + parsedRate + parsedTaxRate;
    }
}
