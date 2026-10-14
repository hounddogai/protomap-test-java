package com.acme.finance.regreport.filing.variance;

import java.util.ArrayList;
import java.util.List;

public record FilingRequestRequiredCostCenterRule(String message) implements FilingRequestRule {
    @Override
    public List<String> check(FilingRequest item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
