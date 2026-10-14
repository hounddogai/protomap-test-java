package com.acme.finance.fpna.scenario.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScenarioReservationViews {
    private ScenarioReservationViews() {}

    public static ScenarioReservationView toScenarioReservationView(ScenarioReservation item) {
        return new ScenarioReservationView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                item.getSource(),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScenarioReservationView> toScenarioReservationViews(List<ScenarioReservation> items) {
        List<ScenarioReservationView> views = new ArrayList<>();
        for (ScenarioReservation item : items) {
            views.add(toScenarioReservationView(item));
        }
        return views;
    }

    public static double sumScenarioReservationView(ScenarioReservationView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        double parsedCeiling = Double.parseDouble(view.ceilingText());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return parsedTaxRate + parsedCeiling + (double) parsedUpdatedAt;
    }
}
