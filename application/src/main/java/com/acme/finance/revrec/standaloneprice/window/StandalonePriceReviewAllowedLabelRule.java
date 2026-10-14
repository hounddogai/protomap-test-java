package com.acme.finance.revrec.standaloneprice.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StandalonePriceReviewAllowedLabelRule(List<String> allowed) implements StandalonePriceReviewRule {
    @Override
    public List<String> check(StandalonePriceReview item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is too long", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
