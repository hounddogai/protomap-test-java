package com.acme.finance.investor.fund.claim;

import java.util.ArrayList;
import java.util.List;

public record FundBatchCounterpartyLengthRule(int maxLength) implements FundBatchRule {
    @Override
    public List<String> check(FundBatch item) {
        int size = item.getCounterparty().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("counterparty is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
