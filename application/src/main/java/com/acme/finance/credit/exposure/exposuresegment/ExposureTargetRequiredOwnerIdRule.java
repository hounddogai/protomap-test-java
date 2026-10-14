package com.acme.finance.credit.exposure.exposuresegment;

import java.util.ArrayList;
import java.util.List;

public record ExposureTargetRequiredOwnerIdRule(String message) implements ExposureTargetRule {
    @Override
    public List<String> check(ExposureTarget item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
