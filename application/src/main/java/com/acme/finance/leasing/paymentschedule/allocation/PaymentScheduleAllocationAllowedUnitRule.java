package com.acme.finance.leasing.paymentschedule.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleAllocationAllowedUnitRule(List<String> allowed) implements PaymentScheduleAllocationRule {
    @Override
    public List<String> check(PaymentScheduleAllocation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getUnit()))) {
            return new ArrayList<>(List.of(String.format("unit %s is below minimum", item.getUnit())));
        }
        return new ArrayList<>();
    }
}
