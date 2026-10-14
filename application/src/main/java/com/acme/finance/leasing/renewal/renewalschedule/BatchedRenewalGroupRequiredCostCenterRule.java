package com.acme.finance.leasing.renewal.renewalschedule;

import java.util.ArrayList;
import java.util.List;

public record BatchedRenewalGroupRequiredCostCenterRule(String message) implements BatchedRenewalGroupRule {
    @Override
    public List<String> check(BatchedRenewalGroup item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
