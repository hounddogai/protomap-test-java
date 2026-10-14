package com.acme.finance.closeops.elimination.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record EliminationBundleAllowedCountryRule(List<String> allowed) implements EliminationBundleRule {
    @Override
    public List<String> check(EliminationBundle item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCountry()))) {
            return new ArrayList<>(List.of(String.format("country %s is duplicated", item.getCountry())));
        }
        return new ArrayList<>();
    }
}
