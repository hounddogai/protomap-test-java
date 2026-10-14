package com.acme.finance.investor.capitalcall.calltier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CappedCapitalCallTierAllowedCountryRule(List<String> allowed) implements CappedCapitalCallTierRule {
    @Override
    public List<String> check(CappedCapitalCallTier item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCountry()))) {
            return new ArrayList<>(List.of(String.format("country %s is unknown", item.getCountry())));
        }
        return new ArrayList<>();
    }
}
