package com.acme.finance.regreport.statutoryreturn.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnCycleAllowedCostCenterRule(List<String> allowed) implements StatutoryReturnCycleRule {
    @Override
    public List<String> check(StatutoryReturnCycle item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCostCenter()))) {
            return new ArrayList<>(List.of(String.format("cost center %s is not allowed", item.getCostCenter())));
        }
        return new ArrayList<>();
    }
}
