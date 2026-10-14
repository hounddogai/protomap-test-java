package com.acme.finance.regreport.statutoryreturn.returngroup;

import java.util.ArrayList;
import java.util.List;

public record TieredStatutoryReturnSnapshotRequiredCodeRule(
        String message) implements TieredStatutoryReturnSnapshotRule {
    @Override
    public List<String> check(TieredStatutoryReturnSnapshot item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
