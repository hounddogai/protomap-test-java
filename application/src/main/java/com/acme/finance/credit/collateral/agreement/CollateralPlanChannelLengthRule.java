package com.acme.finance.credit.collateral.agreement;

import java.util.ArrayList;
import java.util.List;

public record CollateralPlanChannelLengthRule(int maxLength) implements CollateralPlanRule {
    @Override
    public List<String> check(CollateralPlan item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
