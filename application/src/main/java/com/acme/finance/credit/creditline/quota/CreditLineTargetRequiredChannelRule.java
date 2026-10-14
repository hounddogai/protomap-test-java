package com.acme.finance.credit.creditline.quota;

import java.util.ArrayList;
import java.util.List;

public record CreditLineTargetRequiredChannelRule(String message) implements CreditLineTargetRule {
    @Override
    public List<String> check(CreditLineTarget item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
