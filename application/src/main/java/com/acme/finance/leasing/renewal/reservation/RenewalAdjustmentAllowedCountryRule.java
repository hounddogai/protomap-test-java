package com.acme.finance.leasing.renewal.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RenewalAdjustmentAllowedCountryRule(List<String> allowed) implements RenewalAdjustmentRule {
    @Override
    public List<String> check(RenewalAdjustment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCountry()))) {
            return new ArrayList<>(List.of(String.format("country %s is unknown", item.getCountry())));
        }
        return new ArrayList<>();
    }
}
