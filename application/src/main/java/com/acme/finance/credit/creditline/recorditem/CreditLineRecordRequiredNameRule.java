package com.acme.finance.credit.creditline.recorditem;

import java.util.ArrayList;
import java.util.List;

public record CreditLineRecordRequiredNameRule(String message) implements CreditLineRecordRule {
    @Override
    public List<String> check(CreditLineRecord item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
