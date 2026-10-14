package com.acme.finance.leasing.paymentschedule.recorditem;

import java.util.ArrayList;
import java.util.List;

public record RegionalPaymentScheduleProposalFloorValueRangeRule(
        double min,
        double max) implements RegionalPaymentScheduleProposalRule {
    @Override
    public List<String> check(RegionalPaymentScheduleProposal item) {
        double value = item.getFloorValue();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("floor value %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
