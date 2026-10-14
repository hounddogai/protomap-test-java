package com.acme.finance.fpna.driver.milestone;

import java.util.ArrayList;
import java.util.List;

public record GlobalDriverRecordRequiredCodeRule(String message) implements GlobalDriverRecordRule {
    @Override
    public List<String> check(GlobalDriverRecord item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
