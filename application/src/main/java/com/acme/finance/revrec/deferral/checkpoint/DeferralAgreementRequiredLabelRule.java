package com.acme.finance.revrec.deferral.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record DeferralAgreementRequiredLabelRule(String message) implements DeferralAgreementRule {
    @Override
    public List<String> check(DeferralAgreement item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
