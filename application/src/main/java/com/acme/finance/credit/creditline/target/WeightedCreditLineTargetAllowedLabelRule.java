package com.acme.finance.credit.creditline.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record WeightedCreditLineTargetAllowedLabelRule(List<String> allowed) implements WeightedCreditLineTargetRule {
    @Override
    public List<String> check(WeightedCreditLineTarget item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is stale", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
