package com.acme.finance.leasing.rightofuse.rollup;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseRollupSourceLengthRule(int maxLength) implements RightOfUseRollupRule {
    @Override
    public List<String> check(RightOfUseRollup item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
