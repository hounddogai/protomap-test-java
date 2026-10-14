package com.acme.finance.credit.exposure.claim;

import java.util.ArrayList;
import java.util.List;

public record ExposureClaimRequiredCodeRule(String message) implements ExposureClaimRule {
    @Override
    public List<String> check(ExposureClaim item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
