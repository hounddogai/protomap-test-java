package com.acme.finance.regreport.statutoryreturn.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StatutoryReturnRequestViews {
    private StatutoryReturnRequestViews() {}

    public static StatutoryReturnRequestView toStatutoryReturnRequestView(StatutoryReturnRequest item) {
        return new StatutoryReturnRequestView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                Integer.toString(item.getSequence()),
                Integer.toString(item.getWindowDays()),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StatutoryReturnRequestView> toStatutoryReturnRequestViews(List<StatutoryReturnRequest> items) {
        List<StatutoryReturnRequestView> views = new ArrayList<>();
        for (StatutoryReturnRequest item : items) {
            views.add(toStatutoryReturnRequestView(item));
        }
        return views;
    }

    public static double sumStatutoryReturnRequestView(StatutoryReturnRequestView view) {
        int parsedSequence = Integer.parseInt(view.sequence());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return (double) parsedSequence + (double) parsedWindowDays + (double) parsedCapacity;
    }
}
