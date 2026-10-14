package com.acme.finance.taxops.taxlot.plan;

import java.util.ArrayList;
import java.util.List;

public record TaxLotNoticeRequiredChannelRule(String message) implements TaxLotNoticeRule {
    @Override
    public List<String> check(TaxLotNotice item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
