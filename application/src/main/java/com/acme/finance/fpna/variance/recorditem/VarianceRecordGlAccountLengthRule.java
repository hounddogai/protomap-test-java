package com.acme.finance.fpna.variance.recorditem;

import java.util.ArrayList;
import java.util.List;

public record VarianceRecordGlAccountLengthRule(int maxLength) implements VarianceRecordRule {
    @Override
    public List<String> check(VarianceRecord item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
