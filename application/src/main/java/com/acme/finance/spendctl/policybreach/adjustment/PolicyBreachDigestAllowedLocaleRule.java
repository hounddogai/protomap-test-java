package com.acme.finance.spendctl.policybreach.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PolicyBreachDigestAllowedLocaleRule(List<String> allowed) implements PolicyBreachDigestRule {
    @Override
    public List<String> check(PolicyBreachDigest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLocale()))) {
            return new ArrayList<>(List.of(String.format("locale %s is not allowed", item.getLocale())));
        }
        return new ArrayList<>();
    }
}
