package com.acme.finance.regreport.submission.budget;

import java.util.ArrayList;
import java.util.List;

public record SubmissionSlotEntityCodeLengthRule(int maxLength) implements SubmissionSlotRule {
    @Override
    public List<String> check(SubmissionSlot item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
