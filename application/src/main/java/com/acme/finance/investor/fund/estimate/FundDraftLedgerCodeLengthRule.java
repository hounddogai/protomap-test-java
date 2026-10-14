package com.acme.finance.investor.fund.estimate;

import java.util.ArrayList;
import java.util.List;

public record FundDraftLedgerCodeLengthRule(int maxLength) implements FundDraftRule {
    @Override
    public List<String> check(FundDraft item) {
        int size = item.getLedgerCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("ledger code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
