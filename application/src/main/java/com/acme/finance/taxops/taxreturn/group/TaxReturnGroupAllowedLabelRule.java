package com.acme.finance.taxops.taxreturn.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TaxReturnGroupAllowedLabelRule(List<String> allowed) implements TaxReturnGroupRule {
    @Override
    public List<String> check(TaxReturnGroup item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is duplicated", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
