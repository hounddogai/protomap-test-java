package com.acme.finance.fpna.headcountplan.ledger;

import java.util.ArrayList;
import java.util.List;

public record RegionalHeadcountPlanLedgerCodeLengthRule(int maxLength) implements RegionalHeadcountPlanLedgerRule {
    @Override
    public List<String> check(RegionalHeadcountPlanLedger item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
