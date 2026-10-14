package com.acme.finance.regreport.validation.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedValidationCheckpointViews {
    private WeightedValidationCheckpointViews() {}

    public static WeightedValidationCheckpointView toWeightedValidationCheckpointView(WeightedValidationCheckpoint item) {
        return new WeightedValidationCheckpointView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedValidationCheckpointView> toWeightedValidationCheckpointViews(List<WeightedValidationCheckpoint> items) {
        List<WeightedValidationCheckpointView> views = new ArrayList<>();
        for (WeightedValidationCheckpoint item : items) {
            views.add(toWeightedValidationCheckpointView(item));
        }
        return views;
    }

    public static double sumWeightedValidationCheckpointView(WeightedValidationCheckpointView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        double parsedAmount = Double.parseDouble(view.amountText());
        int parsedLimit = Integer.parseInt(view.limitText());
        return parsedFxRate + parsedAmount + (double) parsedLimit;
    }
}
