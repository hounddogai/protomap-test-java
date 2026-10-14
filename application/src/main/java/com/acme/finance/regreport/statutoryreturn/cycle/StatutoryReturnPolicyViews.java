package com.acme.finance.regreport.statutoryreturn.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StatutoryReturnPolicyViews {
    private StatutoryReturnPolicyViews() {}

    public static StatutoryReturnPolicyView toStatutoryReturnPolicyView(StatutoryReturnPolicy item) {
        return new StatutoryReturnPolicyView(
                item.getCode(),
                Text.truncate(item.getTitle(), 40),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getPriority()),
                item.getChecksum(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StatutoryReturnPolicyView> toStatutoryReturnPolicyViews(List<StatutoryReturnPolicy> items) {
        List<StatutoryReturnPolicyView> views = new ArrayList<>();
        for (StatutoryReturnPolicy item : items) {
            views.add(toStatutoryReturnPolicyView(item));
        }
        return views;
    }

    public static double sumStatutoryReturnPolicyView(StatutoryReturnPolicyView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        double parsedMargin = Double.parseDouble(view.margin());
        return (double) parsedRetries + parsedCeiling + parsedMargin;
    }
}
