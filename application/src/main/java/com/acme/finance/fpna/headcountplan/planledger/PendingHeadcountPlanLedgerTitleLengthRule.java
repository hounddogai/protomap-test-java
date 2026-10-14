package com.acme.finance.fpna.headcountplan.planledger;

import java.util.ArrayList;
import java.util.List;

public record PendingHeadcountPlanLedgerTitleLengthRule(int maxLength) implements PendingHeadcountPlanLedgerRule {
    @Override
    public List<String> check(PendingHeadcountPlanLedger item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
