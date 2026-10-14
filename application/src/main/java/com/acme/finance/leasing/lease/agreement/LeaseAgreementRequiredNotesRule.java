package com.acme.finance.leasing.lease.agreement;

import java.util.ArrayList;
import java.util.List;

public record LeaseAgreementRequiredNotesRule(String message) implements LeaseAgreementRule {
    @Override
    public List<String> check(LeaseAgreement item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
