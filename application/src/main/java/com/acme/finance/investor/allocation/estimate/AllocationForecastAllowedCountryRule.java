package com.acme.finance.investor.allocation.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AllocationForecastAllowedCountryRule(List<String> allowed) implements AllocationForecastRule {
    @Override
    public List<String> check(AllocationForecast item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCountry()))) {
            return new ArrayList<>(List.of(String.format("country %s is expired", item.getCountry())));
        }
        return new ArrayList<>();
    }
}
