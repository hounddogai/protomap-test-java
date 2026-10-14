package com.acme.finance.leasing.renewal.renewaldraft;

import java.util.ArrayList;
import java.util.List;

public record CappedRenewalDraftNameLengthRule(int maxLength) implements CappedRenewalDraftRule {
    @Override
    public List<String> check(CappedRenewalDraft item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
