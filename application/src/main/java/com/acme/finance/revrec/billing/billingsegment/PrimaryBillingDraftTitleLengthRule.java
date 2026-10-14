package com.acme.finance.revrec.billing.billingsegment;

import java.util.ArrayList;
import java.util.List;

public record PrimaryBillingDraftTitleLengthRule(int maxLength) implements PrimaryBillingDraftRule {
    @Override
    public List<String> check(PrimaryBillingDraft item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
