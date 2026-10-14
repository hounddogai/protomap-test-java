package com.acme.finance.credit.rating.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RatingMappingAllowedCurrencyRule(List<String> allowed) implements RatingMappingRule {
    @Override
    public List<String> check(RatingMapping item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCurrency()))) {
            return new ArrayList<>(List.of(String.format("currency %s is inconsistent", item.getCurrency())));
        }
        return new ArrayList<>();
    }
}
