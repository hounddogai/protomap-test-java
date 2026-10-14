package com.acme.finance.leasing.amortization.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AmortizationRecordViews {
    private AmortizationRecordViews() {}

    public static AmortizationRecordView toAmortizationRecordView(AmortizationRecord item) {
        return new AmortizationRecordView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getTimezone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AmortizationRecordView> toAmortizationRecordViews(List<AmortizationRecord> items) {
        List<AmortizationRecordView> views = new ArrayList<>();
        for (AmortizationRecord item : items) {
            views.add(toAmortizationRecordView(item));
        }
        return views;
    }

    public static double sumAmortizationRecordView(AmortizationRecordView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        double parsedBudget = Double.parseDouble(view.budget());
        return (double) parsedGraceDays + parsedBudget;
    }
}
