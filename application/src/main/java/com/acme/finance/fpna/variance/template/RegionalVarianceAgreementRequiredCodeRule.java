package com.acme.finance.fpna.variance.template;

import java.util.ArrayList;
import java.util.List;

public record RegionalVarianceAgreementRequiredCodeRule(String message) implements RegionalVarianceAgreementRule {
    @Override
    public List<String> check(RegionalVarianceAgreement item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
