package com.acme.finance.credit.limitbreach.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryLimitBreachCheckpointViews {
    private PrimaryLimitBreachCheckpointViews() {}

    public static PrimaryLimitBreachCheckpointView toPrimaryLimitBreachCheckpointView(PrimaryLimitBreachCheckpoint item) {
        return new PrimaryLimitBreachCheckpointView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getGraceDays()),
                String.valueOf(item.isApproved()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryLimitBreachCheckpointView> toPrimaryLimitBreachCheckpointViews(List<PrimaryLimitBreachCheckpoint> items) {
        List<PrimaryLimitBreachCheckpointView> views = new ArrayList<>();
        for (PrimaryLimitBreachCheckpoint item : items) {
            views.add(toPrimaryLimitBreachCheckpointView(item));
        }
        return views;
    }

    public static double sumPrimaryLimitBreachCheckpointView(PrimaryLimitBreachCheckpointView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        return parsedTaxRate + (double) parsedGraceDays;
    }
}
