package com.acme.finance.taxops.taxreturn.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TaxReturnAllocationAllowedLabelRule(List<String> allowed) implements TaxReturnAllocationRule {
    @Override
    public List<String> check(TaxReturnAllocation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is out of range", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
