package com.acme.finance.taxops.taxlot.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BatchedTaxLotAllocationAllowedNameRule(List<String> allowed) implements BatchedTaxLotAllocationRule {
    @Override
    public List<String> check(BatchedTaxLotAllocation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is above maximum", item.getName())));
        }
        return new ArrayList<>();
    }
}
