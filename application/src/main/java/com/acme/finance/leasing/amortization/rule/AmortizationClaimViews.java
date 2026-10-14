package com.acme.finance.leasing.amortization.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AmortizationClaimViews {
    private AmortizationClaimViews() {}

    public static AmortizationClaimView toAmortizationClaimView(AmortizationClaim item) {
        return new AmortizationClaimView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Text.truncate(item.getLedgerCode(), 64),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AmortizationClaimView> toAmortizationClaimViews(List<AmortizationClaim> items) {
        List<AmortizationClaimView> views = new ArrayList<>();
        for (AmortizationClaim item : items) {
            views.add(toAmortizationClaimView(item));
        }
        return views;
    }

    public static double sumAmortizationClaimView(AmortizationClaimView view) {
        double parsedScore = Double.parseDouble(view.score());
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return parsedScore + (double) parsedTenorDays + parsedThreshold;
    }
}
