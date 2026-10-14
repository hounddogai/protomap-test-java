package com.acme.finance.spendctl.policybreach.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PolicyBreachBatchAllowedNameRule(List<String> allowed) implements PolicyBreachBatchRule {
    @Override
    public List<String> check(PolicyBreachBatch item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is expired", item.getName())));
        }
        return new ArrayList<>();
    }
}
