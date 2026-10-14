package com.acme.finance.revrec.deferral.allocation;

import java.util.ArrayList;
import java.util.List;

public record DeferralBatchExternalRefLengthRule(int maxLength) implements DeferralBatchRule {
    @Override
    public List<String> check(DeferralBatch item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
