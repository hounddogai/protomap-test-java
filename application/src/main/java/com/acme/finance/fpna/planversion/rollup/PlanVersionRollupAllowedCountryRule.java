package com.acme.finance.fpna.planversion.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PlanVersionRollupAllowedCountryRule(List<String> allowed) implements PlanVersionRollupRule {
    @Override
    public List<String> check(PlanVersionRollup item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCountry()))) {
            return new ArrayList<>(List.of(String.format("country %s is unknown", item.getCountry())));
        }
        return new ArrayList<>();
    }
}
