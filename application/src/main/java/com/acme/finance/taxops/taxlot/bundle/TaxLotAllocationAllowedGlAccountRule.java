package com.acme.finance.taxops.taxlot.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TaxLotAllocationAllowedGlAccountRule(List<String> allowed) implements TaxLotAllocationRule {
    @Override
    public List<String> check(TaxLotAllocation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getGlAccount()))) {
            return new ArrayList<>(List.of(String.format("gl account %s is duplicated", item.getGlAccount())));
        }
        return new ArrayList<>();
    }
}
