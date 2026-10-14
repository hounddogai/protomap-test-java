package com.acme.finance.revrec.schedule.notice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ScheduleDigestAllowedCounterpartyRule(List<String> allowed) implements ScheduleDigestRule {
    @Override
    public List<String> check(ScheduleDigest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCounterparty()))) {
            return new ArrayList<>(List.of(String.format("counterparty %s is too long", item.getCounterparty())));
        }
        return new ArrayList<>();
    }
}
