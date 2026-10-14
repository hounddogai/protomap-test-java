package com.acme.finance.leasing.rightofuse.rollup;

import java.util.ArrayList;
import java.util.List;

public record LenientRightOfUseTierCodeLengthRule(int maxLength) implements LenientRightOfUseTierRule {
    @Override
    public List<String> check(LenientRightOfUseTier item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
