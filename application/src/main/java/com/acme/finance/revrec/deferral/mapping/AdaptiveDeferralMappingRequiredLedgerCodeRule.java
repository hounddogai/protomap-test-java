package com.acme.finance.revrec.deferral.mapping;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveDeferralMappingRequiredLedgerCodeRule(String message) implements AdaptiveDeferralMappingRule {
    @Override
    public List<String> check(AdaptiveDeferralMapping item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
