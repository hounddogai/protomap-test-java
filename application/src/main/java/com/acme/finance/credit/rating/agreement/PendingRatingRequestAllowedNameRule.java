package com.acme.finance.credit.rating.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PendingRatingRequestAllowedNameRule(List<String> allowed) implements PendingRatingRequestRule {
    @Override
    public List<String> check(PendingRatingRequest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is unknown", item.getName())));
        }
        return new ArrayList<>();
    }
}
