package com.acme.finance.credit.creditline.checkpoint;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CreditLineCheckpointViews {
    private CreditLineCheckpointViews() {}

    public static CreditLineCheckpointView toCreditLineCheckpointView(CreditLineCheckpoint item) {
        return new CreditLineCheckpointView(
                item.getCode(),
                item.getTitle(),
                item.getRegion(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getCapacity()),
                item.getSource(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getStartsAt()),
                item.getCostCenter(),
                item.getCountry(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CreditLineCheckpointView> toCreditLineCheckpointViews(List<CreditLineCheckpoint> items) {
        List<CreditLineCheckpointView> views = new ArrayList<>();
        for (CreditLineCheckpoint item : items) {
            views.add(toCreditLineCheckpointView(item));
        }
        return views;
    }

    public static double sumCreditLineCheckpointView(CreditLineCheckpointView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        int parsedCapacity = Integer.parseInt(view.capacityText());
        double parsedMargin = Double.parseDouble(view.marginText());
        return parsedAmount + (double) parsedCapacity + parsedMargin;
    }
}
