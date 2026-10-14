package com.acme.finance.fpna.driver.agreement;

import java.util.ArrayList;
import java.util.List;

public record DriverReviewRequiredEntityCodeRule(String message) implements DriverReviewRule {
    @Override
    public List<String> check(DriverReview item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
