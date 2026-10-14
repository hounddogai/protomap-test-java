package com.acme.finance.leasing.paymentschedule.scheduleslot;

import java.util.ArrayList;
import java.util.List;

public record RegionalPaymentSchedulePreferenceLedgerCodeLengthRule(
        int maxLength) implements RegionalPaymentSchedulePreferenceRule {
    @Override
    public List<String> check(RegionalPaymentSchedulePreference item) {
        int size = item.getLedgerCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("ledger code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
