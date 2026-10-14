package com.acme.finance.taxops.taxlot.plan;

import java.util.ArrayList;
import java.util.List;

public record TaxLotNoticeRequiredSourceRule(String message) implements TaxLotNoticeRule {
    @Override
    public List<String> check(TaxLotNotice item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
