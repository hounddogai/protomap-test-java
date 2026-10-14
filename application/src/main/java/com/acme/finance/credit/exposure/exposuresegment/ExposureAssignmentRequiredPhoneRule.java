package com.acme.finance.credit.exposure.exposuresegment;

import java.util.ArrayList;
import java.util.List;

public record ExposureAssignmentRequiredPhoneRule(String message) implements ExposureAssignmentRule {
    @Override
    public List<String> check(ExposureAssignment item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
