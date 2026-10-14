package com.acme.finance.cashmgmt.forecast.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LenientForecastReservationAllowedTimezoneRule(
        List<String> allowed) implements LenientForecastReservationRule {
    @Override
    public List<String> check(LenientForecastReservation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTimezone()))) {
            return new ArrayList<>(List.of(String.format("timezone %s is below minimum", item.getTimezone())));
        }
        return new ArrayList<>();
    }
}
