package com.acme.finance.leasing.rightofuse.userollup;

import java.util.ArrayList;
import java.util.List;

public record ManualRightOfUseRollupRequiredNameRule(String message) implements ManualRightOfUseRollupRule {
    @Override
    public List<String> check(ManualRightOfUseRollup item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
