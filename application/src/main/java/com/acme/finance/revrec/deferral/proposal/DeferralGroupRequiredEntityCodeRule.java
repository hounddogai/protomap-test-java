package com.acme.finance.revrec.deferral.proposal;

import java.util.ArrayList;
import java.util.List;

public record DeferralGroupRequiredEntityCodeRule(String message) implements DeferralGroupRule {
    @Override
    public List<String> check(DeferralGroup item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
