package com.acme.finance.credit.exposure.variance;

import java.util.ArrayList;
import java.util.List;

public record CappedExposureRecordCodeLengthRule(int maxLength) implements CappedExposureRecordRule {
    @Override
    public List<String> check(CappedExposureRecord item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
