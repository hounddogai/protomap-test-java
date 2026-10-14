package com.acme.finance.taxops.taxreturn.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TaxReturnAdjustmentAllowedNameRule(List<String> allowed) implements TaxReturnAdjustmentRule {
    @Override
    public List<String> check(TaxReturnAdjustment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is out of range", item.getName())));
        }
        return new ArrayList<>();
    }
}
