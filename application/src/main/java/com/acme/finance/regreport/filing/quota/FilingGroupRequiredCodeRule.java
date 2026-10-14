package com.acme.finance.regreport.filing.quota;

import java.util.ArrayList;
import java.util.List;

public record FilingGroupRequiredCodeRule(String message) implements FilingGroupRule {
    @Override
    public List<String> check(FilingGroup item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
