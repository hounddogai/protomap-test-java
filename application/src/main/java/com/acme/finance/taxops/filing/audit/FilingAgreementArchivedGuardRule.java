package com.acme.finance.taxops.filing.audit;

import java.util.ArrayList;
import java.util.List;

public record FilingAgreementArchivedGuardRule(double limit) implements FilingAgreementRule {
    @Override
    public List<String> check(FilingAgreement item) {
        if (item.isArchived() && item.getDiscount() > limit) {
            return new ArrayList<>(List.of(
                    String.format("discount %s exceeds %s while archived", item.getDiscount(), limit)));
        }
        return new ArrayList<>();
    }
}
