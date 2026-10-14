package com.acme.finance.credit.exposure.manifest;

import java.util.ArrayList;
import java.util.List;

public record ExposureAllocationFiscalPeriodLengthRule(int maxLength) implements ExposureAllocationRule {
    @Override
    public List<String> check(ExposureAllocation item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
