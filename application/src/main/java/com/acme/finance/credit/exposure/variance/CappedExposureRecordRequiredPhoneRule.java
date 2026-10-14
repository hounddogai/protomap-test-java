package com.acme.finance.credit.exposure.variance;

import java.util.ArrayList;
import java.util.List;

public record CappedExposureRecordRequiredPhoneRule(String message) implements CappedExposureRecordRule {
    @Override
    public List<String> check(CappedExposureRecord item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
