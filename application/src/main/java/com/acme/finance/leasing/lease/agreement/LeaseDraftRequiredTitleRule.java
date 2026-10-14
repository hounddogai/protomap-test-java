package com.acme.finance.leasing.lease.agreement;

import java.util.ArrayList;
import java.util.List;

public record LeaseDraftRequiredTitleRule(String message) implements LeaseDraftRule {
    @Override
    public List<String> check(LeaseDraft item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
