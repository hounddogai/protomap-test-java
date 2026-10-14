package com.acme.finance.investor.nav.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record NavBaselineAllowedLocaleRule(List<String> allowed) implements NavBaselineRule {
    @Override
    public List<String> check(NavBaseline item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLocale()))) {
            return new ArrayList<>(List.of(String.format("locale %s is missing", item.getLocale())));
        }
        return new ArrayList<>();
    }
}
