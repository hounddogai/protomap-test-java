package com.acme.finance.leasing.rightofuse.request;

import java.util.ArrayList;
import java.util.List;

public record RollingRightOfUseRecordRequiredCodeRule(String message) implements RollingRightOfUseRecordRule {
    @Override
    public List<String> check(RollingRightOfUseRecord item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
