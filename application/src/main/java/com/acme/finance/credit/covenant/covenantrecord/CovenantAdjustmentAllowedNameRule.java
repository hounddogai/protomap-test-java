package com.acme.finance.credit.covenant.covenantrecord;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CovenantAdjustmentAllowedNameRule(List<String> allowed) implements CovenantAdjustmentRule {
    @Override
    public List<String> check(CovenantAdjustment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is stale", item.getName())));
        }
        return new ArrayList<>();
    }
}
