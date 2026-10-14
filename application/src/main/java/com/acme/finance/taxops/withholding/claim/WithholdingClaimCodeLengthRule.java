package com.acme.finance.taxops.withholding.claim;

import java.util.ArrayList;
import java.util.List;

public record WithholdingClaimCodeLengthRule(int maxLength) implements WithholdingClaimRule {
    @Override
    public List<String> check(WithholdingClaim item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
