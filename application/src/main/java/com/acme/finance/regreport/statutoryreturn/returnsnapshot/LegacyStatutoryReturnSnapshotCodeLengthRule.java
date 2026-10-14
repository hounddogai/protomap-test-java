package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

import java.util.ArrayList;
import java.util.List;

public record LegacyStatutoryReturnSnapshotCodeLengthRule(int maxLength) implements LegacyStatutoryReturnSnapshotRule {
    @Override
    public List<String> check(LegacyStatutoryReturnSnapshot item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
