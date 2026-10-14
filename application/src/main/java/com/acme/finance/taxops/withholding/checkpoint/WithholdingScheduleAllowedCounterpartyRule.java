package com.acme.finance.taxops.withholding.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record WithholdingScheduleAllowedCounterpartyRule(List<String> allowed) implements WithholdingScheduleRule {
    @Override
    public List<String> check(WithholdingSchedule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCounterparty()))) {
            return new ArrayList<>(List.of(String.format("counterparty %s is expired", item.getCounterparty())));
        }
        return new ArrayList<>();
    }
}
