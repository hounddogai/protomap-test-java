package com.acme.finance.leasing.amortization.amortizationcycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AmortizationExceptionViews {
    private AmortizationExceptionViews() {}

    public static AmortizationExceptionView toAmortizationExceptionView(AmortizationException item) {
        return new AmortizationExceptionView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                Text.truncate(item.getReviewer(), 80),
                Text.truncate(item.getLedgerCode(), 120),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getCreatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AmortizationExceptionView> toAmortizationExceptionViews(List<AmortizationException> items) {
        List<AmortizationExceptionView> views = new ArrayList<>();
        for (AmortizationException item : items) {
            views.add(toAmortizationExceptionView(item));
        }
        return views;
    }

    public static double sumAmortizationExceptionView(AmortizationExceptionView view) {
        double parsedMinimum = Double.parseDouble(view.minimum());
        int parsedExpiresAt = Integer.parseInt(view.expiresAtText());
        int parsedAttempts = Integer.parseInt(view.attempts());
        return parsedMinimum + (double) parsedExpiresAt + (double) parsedAttempts;
    }
}
