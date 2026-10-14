package com.acme.finance.credit.exposure.entry;

import java.util.ArrayList;
import java.util.List;

public record TieredExposureQuotaCodeLengthRule(int maxLength) implements TieredExposureQuotaRule {
    @Override
    public List<String> check(TieredExposureQuota item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
