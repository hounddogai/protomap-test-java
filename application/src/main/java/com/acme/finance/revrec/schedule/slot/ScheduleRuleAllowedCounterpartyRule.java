package com.acme.finance.revrec.schedule.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ScheduleRuleAllowedCounterpartyRule(List<String> allowed) implements ScheduleRuleRule {
    @Override
    public List<String> check(ScheduleRule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCounterparty()))) {
            return new ArrayList<>(List.of(String.format("counterparty %s is inconsistent", item.getCounterparty())));
        }
        return new ArrayList<>();
    }
}
