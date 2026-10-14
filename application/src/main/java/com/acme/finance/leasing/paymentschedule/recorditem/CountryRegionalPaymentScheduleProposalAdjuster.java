package com.acme.finance.leasing.paymentschedule.recorditem;

import java.util.Map;

public record CountryRegionalPaymentScheduleProposalAdjuster(
        Map<String, Double> factors) implements RegionalPaymentScheduleProposalFactor {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(RegionalPaymentScheduleProposal item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
