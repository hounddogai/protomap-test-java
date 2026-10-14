package com.acme.finance.credit.exposure.exposuresegment;

import java.util.ArrayList;
import java.util.List;

public record ExposureTargetOwnerIdLengthRule(int maxLength) implements ExposureTargetRule {
    @Override
    public List<String> check(ExposureTarget item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
