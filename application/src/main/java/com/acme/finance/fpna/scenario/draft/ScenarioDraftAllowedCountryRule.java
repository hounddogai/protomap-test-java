package com.acme.finance.fpna.scenario.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ScenarioDraftAllowedCountryRule(List<String> allowed) implements ScenarioDraftRule {
    @Override
    public List<String> check(ScenarioDraft item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCountry()))) {
            return new ArrayList<>(List.of(String.format("country %s is unknown", item.getCountry())));
        }
        return new ArrayList<>();
    }
}
