package com.acme.finance.cashmgmt.cashposition.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ScheduledCashPositionAgreementAllowedLabelRule(
        List<String> allowed) implements ScheduledCashPositionAgreementRule {
    @Override
    public List<String> check(ScheduledCashPositionAgreement item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is too long", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
