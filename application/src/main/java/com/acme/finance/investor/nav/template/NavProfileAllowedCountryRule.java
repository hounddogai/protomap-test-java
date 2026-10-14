package com.acme.finance.investor.nav.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record NavProfileAllowedCountryRule(List<String> allowed) implements NavProfileRule {
    @Override
    public List<String> check(NavProfile item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCountry()))) {
            return new ArrayList<>(List.of(String.format("country %s is inconsistent", item.getCountry())));
        }
        return new ArrayList<>();
    }
}
