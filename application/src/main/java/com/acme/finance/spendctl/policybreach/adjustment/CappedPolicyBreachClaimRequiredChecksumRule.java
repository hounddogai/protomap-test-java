package com.acme.finance.spendctl.policybreach.adjustment;

import java.util.ArrayList;
import java.util.List;

public record CappedPolicyBreachClaimRequiredChecksumRule(String message) implements CappedPolicyBreachClaimRule {
    @Override
    public List<String> check(CappedPolicyBreachClaim item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
