package com.acme.finance.revrec.deferral.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record DeferralAgreementCodeLengthRule(int maxLength) implements DeferralAgreementRule {
    @Override
    public List<String> check(DeferralAgreement item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
