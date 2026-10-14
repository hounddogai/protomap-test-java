package com.acme.finance.leasing.renewal.draft;

import java.util.ArrayList;
import java.util.List;

public record RegionalRenewalDraftRequiredCodeRule(String message) implements RegionalRenewalDraftRule {
    @Override
    public List<String> check(RegionalRenewalDraft item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
