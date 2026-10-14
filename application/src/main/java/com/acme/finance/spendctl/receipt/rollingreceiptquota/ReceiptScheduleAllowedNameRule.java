package com.acme.finance.spendctl.receipt.rollingreceiptquota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ReceiptScheduleAllowedNameRule(List<String> allowed) implements ReceiptScheduleRule {
    @Override
    public List<String> check(ReceiptSchedule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is above maximum", item.getName())));
        }
        return new ArrayList<>();
    }
}
