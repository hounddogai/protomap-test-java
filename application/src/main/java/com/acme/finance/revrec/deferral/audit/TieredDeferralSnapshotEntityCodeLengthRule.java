package com.acme.finance.revrec.deferral.audit;

import java.util.ArrayList;
import java.util.List;

public record TieredDeferralSnapshotEntityCodeLengthRule(int maxLength) implements TieredDeferralSnapshotRule {
    @Override
    public List<String> check(TieredDeferralSnapshot item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
