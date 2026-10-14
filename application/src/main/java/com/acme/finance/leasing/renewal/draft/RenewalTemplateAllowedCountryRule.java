package com.acme.finance.leasing.renewal.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RenewalTemplateAllowedCountryRule(List<String> allowed) implements RenewalTemplateRule {
    @Override
    public List<String> check(RenewalTemplate item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCountry()))) {
            return new ArrayList<>(List.of(String.format("country %s is missing", item.getCountry())));
        }
        return new ArrayList<>();
    }
}
