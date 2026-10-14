package com.acme.finance.leasing.renewal.renewalschedule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BatchedRenewalGroupAllowedCostCenterRule(List<String> allowed) implements BatchedRenewalGroupRule {
    @Override
    public List<String> check(BatchedRenewalGroup item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCostCenter()))) {
            return new ArrayList<>(List.of(String.format("cost center %s is unknown", item.getCostCenter())));
        }
        return new ArrayList<>();
    }
}
