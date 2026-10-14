package com.acme.finance.taxops.taxreturn.review;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TaxReturnMappingAllowedCountryRule(List<String> allowed) implements TaxReturnMappingRule {
    @Override
    public List<String> check(TaxReturnMapping item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCountry()))) {
            return new ArrayList<>(List.of(String.format("country %s is not allowed", item.getCountry())));
        }
        return new ArrayList<>();
    }
}
