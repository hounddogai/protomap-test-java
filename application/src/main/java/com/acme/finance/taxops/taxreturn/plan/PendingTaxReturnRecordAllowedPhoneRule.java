package com.acme.finance.taxops.taxreturn.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PendingTaxReturnRecordAllowedPhoneRule(List<String> allowed) implements PendingTaxReturnRecordRule {
    @Override
    public List<String> check(PendingTaxReturnRecord item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getPhone()))) {
            return new ArrayList<>(List.of(String.format("phone %s is duplicated", item.getPhone())));
        }
        return new ArrayList<>();
    }
}
