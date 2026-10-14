package com.acme.finance.leasing.renewal.renewaldraft;

import java.util.ArrayList;
import java.util.List;

public record CappedRenewalDraftLocaleLengthRule(int maxLength) implements CappedRenewalDraftRule {
    @Override
    public List<String> check(CappedRenewalDraft item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
