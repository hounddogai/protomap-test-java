package com.acme.finance.regreport.attestation.schedule;

import java.util.ArrayList;
import java.util.List;

public record AttestationScheduleValueDateRangeRule(int min, int max) implements AttestationScheduleRule {
    @Override
    public List<String> check(AttestationSchedule item) {
        int value = item.getValueDate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("value date %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("value date %s is above %s", value, max));
        }
        return problems;
    }
}
