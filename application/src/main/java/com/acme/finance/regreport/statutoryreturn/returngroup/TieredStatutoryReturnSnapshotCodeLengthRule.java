package com.acme.finance.regreport.statutoryreturn.returngroup;

import java.util.ArrayList;
import java.util.List;

public record TieredStatutoryReturnSnapshotCodeLengthRule(int maxLength) implements TieredStatutoryReturnSnapshotRule {
    @Override
    public List<String> check(TieredStatutoryReturnSnapshot item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
