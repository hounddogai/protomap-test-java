package com.acme.finance.revrec.performanceobligation.obligationledger;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PerformanceObligationReservationAllowedCountryRule(
        List<String> allowed) implements PerformanceObligationReservationRule {
    @Override
    public List<String> check(PerformanceObligationReservation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCountry()))) {
            return new ArrayList<>(List.of(String.format("country %s is stale", item.getCountry())));
        }
        return new ArrayList<>();
    }
}
