package com.acme.finance.credit.exposure.variance;

import java.util.ArrayList;
import java.util.List;

public record CappedExposureRecordNameLengthRule(int maxLength) implements CappedExposureRecordRule {
    @Override
    public List<String> check(CappedExposureRecord item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
