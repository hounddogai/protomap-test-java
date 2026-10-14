package com.acme.finance.leasing.rightofuse.userollup;

import java.util.ArrayList;
import java.util.List;

public record RightOfUsePolicyCodeLengthRule(int maxLength) implements RightOfUsePolicyRule {
    @Override
    public List<String> check(RightOfUsePolicy item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
