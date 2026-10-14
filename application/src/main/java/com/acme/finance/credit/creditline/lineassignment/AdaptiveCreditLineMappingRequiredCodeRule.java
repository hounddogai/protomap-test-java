package com.acme.finance.credit.creditline.lineassignment;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveCreditLineMappingRequiredCodeRule(String message) implements AdaptiveCreditLineMappingRule {
    @Override
    public List<String> check(AdaptiveCreditLineMapping item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
