package com.acme.finance.regreport.validation.manifest;

import java.util.ArrayList;
import java.util.List;

public record ValidationClaimRequiredReviewerRule(String message) implements ValidationClaimRule {
    @Override
    public List<String> check(ValidationClaim item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
