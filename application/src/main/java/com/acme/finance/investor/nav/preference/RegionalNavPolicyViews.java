package com.acme.finance.investor.nav.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalNavPolicyViews {
    private RegionalNavPolicyViews() {}

    public static RegionalNavPolicyView toRegionalNavPolicyView(RegionalNavPolicy item) {
        return new RegionalNavPolicyView(
                item.getCode(),
                item.getName(),
                item.getContactEmail(),
                Integer.toString(item.getRetries()),
                Text.truncate(item.getTimezone(), 40),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                item.getInvoiceRef(),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getLabel(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalNavPolicyView> toRegionalNavPolicyViews(List<RegionalNavPolicy> items) {
        List<RegionalNavPolicyView> views = new ArrayList<>();
        for (RegionalNavPolicy item : items) {
            views.add(toRegionalNavPolicyView(item));
        }
        return views;
    }

    public static double sumRegionalNavPolicyView(RegionalNavPolicyView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedMaximum = Double.parseDouble(view.maximum());
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        return (double) parsedRetries + parsedMaximum + (double) parsedAttempts;
    }
}
