package com.acme.finance.leasing.rightofuse.userollup;

import java.util.ArrayList;
import java.util.List;

public record ManualRightOfUseRollupTimezoneLengthRule(int maxLength) implements ManualRightOfUseRollupRule {
    @Override
    public List<String> check(ManualRightOfUseRollup item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
