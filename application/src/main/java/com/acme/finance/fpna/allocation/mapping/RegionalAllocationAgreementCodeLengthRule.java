package com.acme.finance.fpna.allocation.mapping;

import java.util.ArrayList;
import java.util.List;

public record RegionalAllocationAgreementCodeLengthRule(int maxLength) implements RegionalAllocationAgreementRule {
    @Override
    public List<String> check(RegionalAllocationAgreement item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
