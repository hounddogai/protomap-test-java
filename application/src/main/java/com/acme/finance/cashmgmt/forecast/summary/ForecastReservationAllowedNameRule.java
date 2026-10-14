package com.acme.finance.cashmgmt.forecast.summary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ForecastReservationAllowedNameRule(List<String> allowed) implements ForecastReservationRule {
    @Override
    public List<String> check(ForecastReservation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is inconsistent", item.getName())));
        }
        return new ArrayList<>();
    }
}
