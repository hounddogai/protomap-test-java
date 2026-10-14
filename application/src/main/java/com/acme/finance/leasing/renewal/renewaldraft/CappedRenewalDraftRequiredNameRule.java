package com.acme.finance.leasing.renewal.renewaldraft;

import java.util.ArrayList;
import java.util.List;

public record CappedRenewalDraftRequiredNameRule(String message) implements CappedRenewalDraftRule {
    @Override
    public List<String> check(CappedRenewalDraft item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
