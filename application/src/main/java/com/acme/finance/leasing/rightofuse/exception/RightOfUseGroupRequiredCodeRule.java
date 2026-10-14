package com.acme.finance.leasing.rightofuse.exception;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseGroupRequiredCodeRule(String message) implements RightOfUseGroupRule {
    @Override
    public List<String> check(RightOfUseGroup item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
