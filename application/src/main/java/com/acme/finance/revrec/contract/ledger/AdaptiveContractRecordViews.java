package com.acme.finance.revrec.contract.ledger;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveContractRecordViews {
    private AdaptiveContractRecordViews() {}

    public static AdaptiveContractRecordView toAdaptiveContractRecordView(AdaptiveContractRecord item) {
        return new AdaptiveContractRecordView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.isPinned()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveContractRecordView> toAdaptiveContractRecordViews(List<AdaptiveContractRecord> items) {
        List<AdaptiveContractRecordView> views = new ArrayList<>();
        for (AdaptiveContractRecord item : items) {
            views.add(toAdaptiveContractRecordView(item));
        }
        return views;
    }

    public static double sumAdaptiveContractRecordView(AdaptiveContractRecordView view) {
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        double parsedThreshold = Double.parseDouble(view.threshold());
        double parsedDiscount = Double.parseDouble(view.discount());
        return (double) parsedAttempts + parsedThreshold + parsedDiscount;
    }
}
