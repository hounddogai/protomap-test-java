package com.acme.finance.credit.rating.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RatingThresholdAllowedCodeRule(List<String> allowed) implements RatingThresholdRule {
    @Override
    public List<String> check(RatingThreshold item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is out of range", item.getCode())));
        }
        return new ArrayList<>();
    }
}
