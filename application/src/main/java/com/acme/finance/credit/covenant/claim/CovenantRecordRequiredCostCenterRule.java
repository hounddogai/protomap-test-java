package com.acme.finance.credit.covenant.claim;

import java.util.ArrayList;
import java.util.List;

public record CovenantRecordRequiredCostCenterRule(String message) implements CovenantRecordRule {
    @Override
    public List<String> check(CovenantRecord item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
