package com.acme.finance.credit.creditline.audit;

import java.util.ArrayList;
import java.util.List;

public record GlobalCreditLineTargetRequiredChannelRule(String message) implements GlobalCreditLineTargetRule {
    @Override
    public List<String> check(GlobalCreditLineTarget item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
