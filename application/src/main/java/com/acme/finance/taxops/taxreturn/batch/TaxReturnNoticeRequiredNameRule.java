package com.acme.finance.taxops.taxreturn.batch;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnNoticeRequiredNameRule(String message) implements TaxReturnNoticeRule {
    @Override
    public List<String> check(TaxReturnNotice item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
