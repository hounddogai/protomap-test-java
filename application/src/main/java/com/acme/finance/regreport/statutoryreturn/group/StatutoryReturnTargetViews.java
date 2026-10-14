package com.acme.finance.regreport.statutoryreturn.group;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StatutoryReturnTargetViews {
    private StatutoryReturnTargetViews() {}

    public static StatutoryReturnTargetView toStatutoryReturnTargetView(StatutoryReturnTarget item) {
        return new StatutoryReturnTargetView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getCapacity()),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.isVisible()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StatutoryReturnTargetView> toStatutoryReturnTargetViews(List<StatutoryReturnTarget> items) {
        List<StatutoryReturnTargetView> views = new ArrayList<>();
        for (StatutoryReturnTarget item : items) {
            views.add(toStatutoryReturnTargetView(item));
        }
        return views;
    }

    public static double sumStatutoryReturnTargetView(StatutoryReturnTargetView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return (double) parsedCapacity + parsedFxRate + (double) parsedExpiresAt;
    }
}
