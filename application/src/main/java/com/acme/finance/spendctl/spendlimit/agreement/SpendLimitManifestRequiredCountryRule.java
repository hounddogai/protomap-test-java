package com.acme.finance.spendctl.spendlimit.agreement;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitManifestRequiredCountryRule(String message) implements SpendLimitManifestRule {
    @Override
    public List<String> check(SpendLimitManifest item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
