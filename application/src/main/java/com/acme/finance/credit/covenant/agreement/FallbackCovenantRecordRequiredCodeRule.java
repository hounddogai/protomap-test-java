package com.acme.finance.credit.covenant.agreement;

import java.util.ArrayList;
import java.util.List;

public record FallbackCovenantRecordRequiredCodeRule(String message) implements FallbackCovenantRecordRule {
    @Override
    public List<String> check(FallbackCovenantRecord item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
