package com.acme.finance.credit.rating.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AdaptiveRatingRuleAllowedEntityCodeRule(List<String> allowed) implements AdaptiveRatingRuleRule {
    @Override
    public List<String> check(AdaptiveRatingRule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getEntityCode()))) {
            return new ArrayList<>(List.of(String.format("entity code %s is stale", item.getEntityCode())));
        }
        return new ArrayList<>();
    }
}
