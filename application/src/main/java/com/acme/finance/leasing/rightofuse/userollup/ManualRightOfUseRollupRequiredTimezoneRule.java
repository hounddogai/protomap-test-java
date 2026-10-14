package com.acme.finance.leasing.rightofuse.userollup;

import java.util.ArrayList;
import java.util.List;

public record ManualRightOfUseRollupRequiredTimezoneRule(String message) implements ManualRightOfUseRollupRule {
    @Override
    public List<String> check(ManualRightOfUseRollup item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
