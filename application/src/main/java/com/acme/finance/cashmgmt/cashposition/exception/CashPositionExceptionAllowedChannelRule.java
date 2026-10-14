package com.acme.finance.cashmgmt.cashposition.exception;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CashPositionExceptionAllowedChannelRule(List<String> allowed) implements CashPositionExceptionRule {
    @Override
    public List<String> check(CashPositionException item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getChannel()))) {
            return new ArrayList<>(List.of(String.format("channel %s is not allowed", item.getChannel())));
        }
        return new ArrayList<>();
    }
}
