package com.acme.finance.taxops.provision.recorditem;

import java.util.ArrayList;
import java.util.List;

public record ProvisionSummaryCostCenterLengthRule(int maxLength) implements ProvisionSummaryRule {
    @Override
    public List<String> check(ProvisionSummary item) {
        int size = item.getCostCenter().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("cost center is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
