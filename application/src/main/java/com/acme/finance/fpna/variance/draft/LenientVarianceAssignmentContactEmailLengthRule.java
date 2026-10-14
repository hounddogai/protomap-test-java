package com.acme.finance.fpna.variance.draft;

import java.util.ArrayList;
import java.util.List;

public record LenientVarianceAssignmentContactEmailLengthRule(int maxLength) implements LenientVarianceAssignmentRule {
    @Override
    public List<String> check(LenientVarianceAssignment item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
