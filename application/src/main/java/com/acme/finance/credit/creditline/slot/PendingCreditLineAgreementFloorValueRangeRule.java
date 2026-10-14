package com.acme.finance.credit.creditline.slot;

import java.util.ArrayList;
import java.util.List;

public record PendingCreditLineAgreementFloorValueRangeRule(
        double min,
        double max) implements PendingCreditLineAgreementRule {
    @Override
    public List<String> check(PendingCreditLineAgreement item) {
        double value = item.getFloorValue();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("floor value %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
