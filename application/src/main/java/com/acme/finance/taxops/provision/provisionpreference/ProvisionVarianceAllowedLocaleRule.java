package com.acme.finance.taxops.provision.provisionpreference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ProvisionVarianceAllowedLocaleRule(List<String> allowed) implements ProvisionVarianceRule {
    @Override
    public List<String> check(ProvisionVariance item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLocale()))) {
            return new ArrayList<>(List.of(String.format("locale %s is missing", item.getLocale())));
        }
        return new ArrayList<>();
    }
}
