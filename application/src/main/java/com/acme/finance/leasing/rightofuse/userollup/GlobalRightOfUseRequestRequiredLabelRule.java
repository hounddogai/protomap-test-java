package com.acme.finance.leasing.rightofuse.userollup;

import java.util.ArrayList;
import java.util.List;

public record GlobalRightOfUseRequestRequiredLabelRule(String message) implements GlobalRightOfUseRequestRule {
    @Override
    public List<String> check(GlobalRightOfUseRequest item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
