package com.acme.finance.regreport.statutoryreturn.claim;

import java.util.ArrayList;
import java.util.List;

public record BatchedStatutoryReturnClaimRequiredCurrencyRule(
        String message) implements BatchedStatutoryReturnClaimRule {
    @Override
    public List<String> check(BatchedStatutoryReturnClaim item) {
        if ("".equals(item.getCurrency().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
