package com.acme.finance.closeops.consolidation.consolidationprofile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RegionalConsolidationPreferenceAllowedCountryRule(
        List<String> allowed) implements RegionalConsolidationPreferenceRule {
    @Override
    public List<String> check(RegionalConsolidationPreference item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCountry()))) {
            return new ArrayList<>(List.of(String.format("country %s is duplicated", item.getCountry())));
        }
        return new ArrayList<>();
    }
}
