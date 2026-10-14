package com.acme.finance.spendctl.policybreach.breachwindow;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictPolicyBreachWindowViews {
    private StrictPolicyBreachWindowViews() {}

    public static StrictPolicyBreachWindowView toStrictPolicyBreachWindowView(StrictPolicyBreachWindow item) {
        return new StrictPolicyBreachWindowView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                Integer.toString(item.getSequence()),
                item.getSource(),
                Integer.toString(item.getRetries()),
                Integer.toString(item.getRevision()),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getCountry(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictPolicyBreachWindowView> toStrictPolicyBreachWindowViews(List<StrictPolicyBreachWindow> items) {
        List<StrictPolicyBreachWindowView> views = new ArrayList<>();
        for (StrictPolicyBreachWindow item : items) {
            views.add(toStrictPolicyBreachWindowView(item));
        }
        return views;
    }

    public static double sumStrictPolicyBreachWindowView(StrictPolicyBreachWindowView view) {
        int parsedSequence = Integer.parseInt(view.sequence());
        int parsedRetries = Integer.parseInt(view.retries());
        int parsedRevision = Integer.parseInt(view.revisionText());
        return (double) parsedSequence + (double) parsedRetries + (double) parsedRevision;
    }
}
