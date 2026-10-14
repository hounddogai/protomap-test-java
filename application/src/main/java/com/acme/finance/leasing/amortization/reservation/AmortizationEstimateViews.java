package com.acme.finance.leasing.amortization.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AmortizationEstimateViews {
    private AmortizationEstimateViews() {}

    public static AmortizationEstimateView toAmortizationEstimateView(AmortizationEstimate item) {
        return new AmortizationEstimateView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                Integer.toString(item.getSequence()),
                Text.truncate(item.getCountry(), 40),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AmortizationEstimateView> toAmortizationEstimateViews(List<AmortizationEstimate> items) {
        List<AmortizationEstimateView> views = new ArrayList<>();
        for (AmortizationEstimate item : items) {
            views.add(toAmortizationEstimateView(item));
        }
        return views;
    }

    public static double sumAmortizationEstimateView(AmortizationEstimateView view) {
        int parsedSequence = Integer.parseInt(view.sequenceText());
        double parsedMinimum = Double.parseDouble(view.minimumText());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        return (double) parsedSequence + parsedMinimum + parsedApprovalLimit;
    }
}
