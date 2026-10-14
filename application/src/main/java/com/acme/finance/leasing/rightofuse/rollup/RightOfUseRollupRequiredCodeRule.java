package com.acme.finance.leasing.rightofuse.rollup;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseRollupRequiredCodeRule(String message) implements RightOfUseRollupRule {
    @Override
    public List<String> check(RightOfUseRollup item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
