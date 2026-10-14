package com.acme.finance.credit.rating.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BatchedRatingAdjustmentAllowedCodeRule(List<String> allowed) implements BatchedRatingAdjustmentRule {
    @Override
    public List<String> check(BatchedRatingAdjustment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is too long", item.getCode())));
        }
        return new ArrayList<>();
    }
}
