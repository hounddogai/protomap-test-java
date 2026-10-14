package com.acme.finance.fpna.headcountplan.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AdaptiveHeadcountPlanCheckpointAllowedCurrencyRule(
        List<String> allowed) implements AdaptiveHeadcountPlanCheckpointRule {
    @Override
    public List<String> check(AdaptiveHeadcountPlanCheckpoint item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCurrency()))) {
            return new ArrayList<>(List.of(String.format("currency %s is duplicated", item.getCurrency())));
        }
        return new ArrayList<>();
    }
}
