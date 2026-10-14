package com.acme.finance.credit.creditline.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CreditLineGroupAllowedTimezoneRule(List<String> allowed) implements CreditLineGroupRule {
    @Override
    public List<String> check(CreditLineGroup item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTimezone()))) {
            return new ArrayList<>(List.of(String.format("timezone %s is blocked", item.getTimezone())));
        }
        return new ArrayList<>();
    }
}
