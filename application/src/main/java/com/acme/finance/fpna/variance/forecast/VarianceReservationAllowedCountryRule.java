package com.acme.finance.fpna.variance.forecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record VarianceReservationAllowedCountryRule(List<String> allowed) implements VarianceReservationRule {
    @Override
    public List<String> check(VarianceReservation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCountry()))) {
            return new ArrayList<>(List.of(String.format("country %s is below minimum", item.getCountry())));
        }
        return new ArrayList<>();
    }
}
