package com.acme.finance.regreport.statutoryreturn.group;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StatutoryReturnGroupViews {
    private StatutoryReturnGroupViews() {}

    public static StatutoryReturnGroupView toStatutoryReturnGroupView(StatutoryReturnGroup item) {
        return new StatutoryReturnGroupView(
                item.getCode(),
                item.getLabel(),
                item.getGlAccount(),
                item.getChannel(),
                item.getPhone(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StatutoryReturnGroupView> toStatutoryReturnGroupViews(List<StatutoryReturnGroup> items) {
        List<StatutoryReturnGroupView> views = new ArrayList<>();
        for (StatutoryReturnGroup item : items) {
            views.add(toStatutoryReturnGroupView(item));
        }
        return views;
    }

    public static double sumStatutoryReturnGroupView(StatutoryReturnGroupView view) {
        double parsedRatio = Double.parseDouble(view.ratioText());
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        int parsedQuantity = Integer.parseInt(view.quantity());
        return parsedRatio + (double) parsedGraceDays + (double) parsedQuantity;
    }
}
