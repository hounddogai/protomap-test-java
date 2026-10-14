package com.acme.finance.credit.exposure.snapshot;

import java.util.ArrayList;
import java.util.List;

public record ExposureSnapshotLedgerCodeLengthRule(int maxLength) implements ExposureSnapshotRule {
    @Override
    public List<String> check(ExposureSnapshot item) {
        int size = item.getLedgerCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("ledger code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
