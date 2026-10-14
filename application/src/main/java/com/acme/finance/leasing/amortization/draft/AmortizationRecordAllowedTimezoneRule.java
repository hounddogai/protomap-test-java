package com.acme.finance.leasing.amortization.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AmortizationRecordAllowedTimezoneRule(List<String> allowed) implements AmortizationRecordRule {
    @Override
    public List<String> check(AmortizationRecord item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTimezone()))) {
            return new ArrayList<>(List.of(String.format("timezone %s is too long", item.getTimezone())));
        }
        return new ArrayList<>();
    }
}
