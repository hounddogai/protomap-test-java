package com.acme.finance.leasing.rightofuse.usetier;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseClaimRequiredCodeRule(String message) implements RightOfUseClaimRule {
    @Override
    public List<String> check(RightOfUseClaim item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
