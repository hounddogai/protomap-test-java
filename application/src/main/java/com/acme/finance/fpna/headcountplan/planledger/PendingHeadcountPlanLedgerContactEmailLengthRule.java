package com.acme.finance.fpna.headcountplan.planledger;

import java.util.ArrayList;
import java.util.List;

public record PendingHeadcountPlanLedgerContactEmailLengthRule(
        int maxLength) implements PendingHeadcountPlanLedgerRule {
    @Override
    public List<String> check(PendingHeadcountPlanLedger item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
