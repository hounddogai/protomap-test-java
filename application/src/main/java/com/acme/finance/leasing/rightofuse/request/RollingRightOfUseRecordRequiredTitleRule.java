package com.acme.finance.leasing.rightofuse.request;

import java.util.ArrayList;
import java.util.List;

public record RollingRightOfUseRecordRequiredTitleRule(String message) implements RollingRightOfUseRecordRule {
    @Override
    public List<String> check(RollingRightOfUseRecord item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
