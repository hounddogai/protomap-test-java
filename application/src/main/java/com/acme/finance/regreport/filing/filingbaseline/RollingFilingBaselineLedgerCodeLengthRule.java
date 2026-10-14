package com.acme.finance.regreport.filing.filingbaseline;

import java.util.ArrayList;
import java.util.List;

public record RollingFilingBaselineLedgerCodeLengthRule(int maxLength) implements RollingFilingBaselineRule {
    @Override
    public List<String> check(RollingFilingBaseline item) {
        int size = item.getLedgerCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("ledger code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
