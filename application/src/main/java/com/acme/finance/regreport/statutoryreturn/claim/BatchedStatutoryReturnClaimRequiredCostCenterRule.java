package com.acme.finance.regreport.statutoryreturn.claim;

import java.util.ArrayList;
import java.util.List;

public record BatchedStatutoryReturnClaimRequiredCostCenterRule(
        String message) implements BatchedStatutoryReturnClaimRule {
    @Override
    public List<String> check(BatchedStatutoryReturnClaim item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
