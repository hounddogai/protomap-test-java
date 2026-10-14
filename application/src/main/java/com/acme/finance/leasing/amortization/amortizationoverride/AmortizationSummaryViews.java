package com.acme.finance.leasing.amortization.amortizationoverride;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AmortizationSummaryViews {
    private AmortizationSummaryViews() {}

    public static AmortizationSummaryView toAmortizationSummaryView(AmortizationSummary item) {
        return new AmortizationSummaryView(
                item.getCode(),
                item.getLabel(),
                String.valueOf(item.isActive()),
                Text.truncate(item.getCategory(), 64),
                item.getGlAccount(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getCreatedAt()),
                item.getUnit(),
                String.valueOf(item.isPinned()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AmortizationSummaryView> toAmortizationSummaryViews(List<AmortizationSummary> items) {
        List<AmortizationSummaryView> views = new ArrayList<>();
        for (AmortizationSummary item : items) {
            views.add(toAmortizationSummaryView(item));
        }
        return views;
    }

    public static double sumAmortizationSummaryView(AmortizationSummaryView view) {
        double parsedAmount = Double.parseDouble(view.amountText());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return parsedAmount + (double) parsedCreatedAt;
    }
}
