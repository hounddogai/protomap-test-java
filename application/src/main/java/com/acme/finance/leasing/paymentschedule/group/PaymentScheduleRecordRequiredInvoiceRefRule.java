package com.acme.finance.leasing.paymentschedule.group;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleRecordRequiredInvoiceRefRule(String message) implements PaymentScheduleRecordRule {
    @Override
    public List<String> check(PaymentScheduleRecord item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
