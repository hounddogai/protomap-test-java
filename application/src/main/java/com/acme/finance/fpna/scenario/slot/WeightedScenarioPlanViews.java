package com.acme.finance.fpna.scenario.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedScenarioPlanViews {
    private WeightedScenarioPlanViews() {}

    public static WeightedScenarioPlanView toWeightedScenarioPlanView(WeightedScenarioPlan item) {
        return new WeightedScenarioPlanView(
                Text.truncate(item.getCode(), 120),
                item.getTitle(),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Integer.toString(item.getVersion()),
                item.getSummary(),
                item.getContactEmail(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                item.getOwnerId(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedScenarioPlanView> toWeightedScenarioPlanViews(List<WeightedScenarioPlan> items) {
        List<WeightedScenarioPlanView> views = new ArrayList<>();
        for (WeightedScenarioPlan item : items) {
            views.add(toWeightedScenarioPlanView(item));
        }
        return views;
    }

    public static double sumWeightedScenarioPlanView(WeightedScenarioPlanView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        int parsedQuantity = Integer.parseInt(view.quantityText());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return (double) parsedExpiresAt + (double) parsedQuantity + parsedFxRate;
    }
}
