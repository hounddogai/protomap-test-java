package com.acme.finance.leasing.rightofuse.manifest;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseBaselineCodeLengthRule(int maxLength) implements RightOfUseBaselineRule {
    @Override
    public List<String> check(RightOfUseBaseline item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
