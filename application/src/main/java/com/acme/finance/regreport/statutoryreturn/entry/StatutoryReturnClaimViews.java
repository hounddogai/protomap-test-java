package com.acme.finance.regreport.statutoryreturn.entry;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StatutoryReturnClaimViews {
    private StatutoryReturnClaimViews() {}

    public static StatutoryReturnClaimView toStatutoryReturnClaimView(StatutoryReturnClaim item) {
        return new StatutoryReturnClaimView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getSource(),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.isActive()),
                Text.truncate(item.getGlAccount(), 120),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StatutoryReturnClaimView> toStatutoryReturnClaimViews(List<StatutoryReturnClaim> items) {
        List<StatutoryReturnClaimView> views = new ArrayList<>();
        for (StatutoryReturnClaim item : items) {
            views.add(toStatutoryReturnClaimView(item));
        }
        return views;
    }

    public static double sumStatutoryReturnClaimView(StatutoryReturnClaimView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return parsedInterestRate + (double) parsedAttempts + parsedTaxRate;
    }
}
