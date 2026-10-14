package com.acme.finance.credit.rating.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AdaptiveRatingMappingAllowedNameRule(List<String> allowed) implements AdaptiveRatingMappingRule {
    @Override
    public List<String> check(AdaptiveRatingMapping item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is below minimum", item.getName())));
        }
        return new ArrayList<>();
    }
}
