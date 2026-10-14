package com.acme.finance.leasing.renewal.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TieredRenewalGroupAllowedCostCenterRule(List<String> allowed) implements TieredRenewalGroupRule {
    @Override
    public List<String> check(TieredRenewalGroup item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCostCenter()))) {
            return new ArrayList<>(List.of(String.format("cost center %s is out of range", item.getCostCenter())));
        }
        return new ArrayList<>();
    }
}
