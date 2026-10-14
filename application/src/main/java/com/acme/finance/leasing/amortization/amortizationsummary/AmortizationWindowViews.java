package com.acme.finance.leasing.amortization.amortizationsummary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AmortizationWindowViews {
    private AmortizationWindowViews() {}

    public static AmortizationWindowView toAmortizationWindowView(AmortizationWindow item) {
        return new AmortizationWindowView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                Integer.toString(item.getWindowDays()),
                Text.truncate(item.getPhone(), 120),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AmortizationWindowView> toAmortizationWindowViews(List<AmortizationWindow> items) {
        List<AmortizationWindowView> views = new ArrayList<>();
        for (AmortizationWindow item : items) {
            views.add(toAmortizationWindowView(item));
        }
        return views;
    }

    public static double sumAmortizationWindowView(AmortizationWindowView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        double parsedBudget = Double.parseDouble(view.budget());
        double parsedMargin = Double.parseDouble(view.margin());
        return (double) parsedWindowDays + parsedBudget + parsedMargin;
    }
}
