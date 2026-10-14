package com.acme.finance.revrec.deferral.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record DeferralAgreementRequiredCodeRule(String message) implements DeferralAgreementRule {
    @Override
    public List<String> check(DeferralAgreement item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
