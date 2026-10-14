package com.acme.finance.credit.limitbreach.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LimitBreachDigestAllowedExternalRefRule(List<String> allowed) implements LimitBreachDigestRule {
    @Override
    public List<String> check(LimitBreachDigest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getExternalRef()))) {
            return new ArrayList<>(List.of(String.format("external ref %s is not allowed", item.getExternalRef())));
        }
        return new ArrayList<>();
    }
}
