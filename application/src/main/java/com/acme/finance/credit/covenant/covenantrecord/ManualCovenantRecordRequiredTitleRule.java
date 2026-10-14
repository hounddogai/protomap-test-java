package com.acme.finance.credit.covenant.covenantrecord;

import java.util.ArrayList;
import java.util.List;

public record ManualCovenantRecordRequiredTitleRule(String message) implements ManualCovenantRecordRule {
    @Override
    public List<String> check(ManualCovenantRecord item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
