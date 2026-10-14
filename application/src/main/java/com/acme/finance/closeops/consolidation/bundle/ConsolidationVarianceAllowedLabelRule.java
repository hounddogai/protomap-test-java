package com.acme.finance.closeops.consolidation.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ConsolidationVarianceAllowedLabelRule(List<String> allowed) implements ConsolidationVarianceRule {
    @Override
    public List<String> check(ConsolidationVariance item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is blocked", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
