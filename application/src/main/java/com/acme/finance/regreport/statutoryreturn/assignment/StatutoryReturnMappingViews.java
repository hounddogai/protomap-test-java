package com.acme.finance.regreport.statutoryreturn.assignment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StatutoryReturnMappingViews {
    private StatutoryReturnMappingViews() {}

    public static StatutoryReturnMappingView toStatutoryReturnMappingView(StatutoryReturnMapping item) {
        return new StatutoryReturnMappingView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getTimezone(),
                String.valueOf(item.isVisible()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StatutoryReturnMappingView> toStatutoryReturnMappingViews(List<StatutoryReturnMapping> items) {
        List<StatutoryReturnMappingView> views = new ArrayList<>();
        for (StatutoryReturnMapping item : items) {
            views.add(toStatutoryReturnMappingView(item));
        }
        return views;
    }

    public static double sumStatutoryReturnMappingView(StatutoryReturnMappingView view) {
        double parsedRatio = Double.parseDouble(view.ratio());
        double parsedAmount = Double.parseDouble(view.amountText());
        double parsedRate = Double.parseDouble(view.rate());
        return parsedRatio + parsedAmount + parsedRate;
    }
}
