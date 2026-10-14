package com.acme.finance.taxops.taxreturn.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TaxReturnPolicyAllowedCodeRule(List<String> allowed) implements TaxReturnPolicyRule {
    @Override
    public List<String> check(TaxReturnPolicy item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is blocked", item.getCode())));
        }
        return new ArrayList<>();
    }
}
