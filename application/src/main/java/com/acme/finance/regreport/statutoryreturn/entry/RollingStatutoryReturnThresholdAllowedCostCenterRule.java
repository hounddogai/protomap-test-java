package com.acme.finance.regreport.statutoryreturn.entry;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RollingStatutoryReturnThresholdAllowedCostCenterRule(
        List<String> allowed) implements RollingStatutoryReturnThresholdRule {
    @Override
    public List<String> check(RollingStatutoryReturnThreshold item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCostCenter()))) {
            return new ArrayList<>(List.of(String.format("cost center %s is below minimum", item.getCostCenter())));
        }
        return new ArrayList<>();
    }
}
