package com.acme.finance.leasing.lease.agreement;

import java.util.ArrayList;
import java.util.List;

public record LeaseDraftRequiredCodeRule(String message) implements LeaseDraftRule {
    @Override
    public List<String> check(LeaseDraft item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
