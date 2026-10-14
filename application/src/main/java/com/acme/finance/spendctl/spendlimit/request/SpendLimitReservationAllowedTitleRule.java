package com.acme.finance.spendctl.spendlimit.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SpendLimitReservationAllowedTitleRule(List<String> allowed) implements SpendLimitReservationRule {
    @Override
    public List<String> check(SpendLimitReservation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is out of range", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
