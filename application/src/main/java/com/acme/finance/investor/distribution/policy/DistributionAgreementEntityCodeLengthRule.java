package com.acme.finance.investor.distribution.policy;

import java.util.ArrayList;
import java.util.List;

public record DistributionAgreementEntityCodeLengthRule(int maxLength) implements DistributionAgreementRule {
    @Override
    public List<String> check(DistributionAgreement item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
