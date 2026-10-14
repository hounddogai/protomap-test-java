package com.acme.finance.revrec.deferral.request;

import java.util.ArrayList;
import java.util.List;

public record DeferralRequestLabelLengthRule(int maxLength) implements DeferralRequestRule {
    @Override
    public List<String> check(DeferralRequest item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
