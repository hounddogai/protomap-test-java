package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationDigestExternalRefLengthRule(int maxLength) implements ReconciliationDigestRule {
    @Override
    public List<String> check(ReconciliationDigest item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
