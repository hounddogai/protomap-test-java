package com.acme.finance.regreport.validation.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ValidationScheduleAllowedCounterpartyRule(List<String> allowed) implements ValidationScheduleRule {
    @Override
    public List<String> check(ValidationSchedule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCounterparty()))) {
            return new ArrayList<>(List.of(String.format("counterparty %s is expired", item.getCounterparty())));
        }
        return new ArrayList<>();
    }
}
