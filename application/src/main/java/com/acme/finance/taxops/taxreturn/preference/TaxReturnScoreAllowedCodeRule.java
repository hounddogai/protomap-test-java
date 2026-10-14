package com.acme.finance.taxops.taxreturn.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TaxReturnScoreAllowedCodeRule(List<String> allowed) implements TaxReturnScoreRule {
    @Override
    public List<String> check(TaxReturnScore item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is not allowed", item.getCode())));
        }
        return new ArrayList<>();
    }
}
