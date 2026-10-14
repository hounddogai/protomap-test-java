package com.acme.finance.closeops.reconciliation.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ReconciliationVarianceAllowedCodeRule(List<String> allowed) implements ReconciliationVarianceRule {
    @Override
    public List<String> check(ReconciliationVariance item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is stale", item.getCode())));
        }
        return new ArrayList<>();
    }
}
