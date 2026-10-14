package com.acme.finance.investor.capitalcall.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CapitalCallBundleAllowedCountryRule(List<String> allowed) implements CapitalCallBundleRule {
    @Override
    public List<String> check(CapitalCallBundle item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCountry()))) {
            return new ArrayList<>(List.of(String.format("country %s is inconsistent", item.getCountry())));
        }
        return new ArrayList<>();
    }
}
