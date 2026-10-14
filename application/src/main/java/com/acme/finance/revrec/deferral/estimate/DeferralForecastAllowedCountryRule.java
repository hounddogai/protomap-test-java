package com.acme.finance.revrec.deferral.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DeferralForecastAllowedCountryRule(List<String> allowed) implements DeferralForecastRule {
    @Override
    public List<String> check(DeferralForecast item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCountry()))) {
            return new ArrayList<>(List.of(String.format("country %s is stale", item.getCountry())));
        }
        return new ArrayList<>();
    }
}
