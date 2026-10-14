package com.acme.finance.leasing.rightofuse.metric;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseAgreementRequiredCodeRule(String message) implements RightOfUseAgreementRule {
    @Override
    public List<String> check(RightOfUseAgreement item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
