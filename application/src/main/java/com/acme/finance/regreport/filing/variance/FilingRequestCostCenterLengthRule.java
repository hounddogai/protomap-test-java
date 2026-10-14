package com.acme.finance.regreport.filing.variance;

import java.util.ArrayList;
import java.util.List;

public record FilingRequestCostCenterLengthRule(int maxLength) implements FilingRequestRule {
    @Override
    public List<String> check(FilingRequest item) {
        int size = item.getCostCenter().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("cost center is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
