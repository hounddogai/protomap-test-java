package com.acme.finance.closeops.accrual.window;

import java.util.ArrayList;
import java.util.List;

public record RollingAccrualWindowRequiredChannelRule(String message) implements RollingAccrualWindowRule {
    @Override
    public List<String> check(RollingAccrualWindow item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
