package com.acme.finance.cashmgmt.forecast.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record WeightedForecastReservationAllowedLabelRule(
        List<String> allowed) implements WeightedForecastReservationRule {
    @Override
    public List<String> check(WeightedForecastReservation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is unknown", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
