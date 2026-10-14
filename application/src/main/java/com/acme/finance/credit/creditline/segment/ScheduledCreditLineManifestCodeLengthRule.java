package com.acme.finance.credit.creditline.segment;

import java.util.ArrayList;
import java.util.List;

public record ScheduledCreditLineManifestCodeLengthRule(int maxLength) implements ScheduledCreditLineManifestRule {
    @Override
    public List<String> check(ScheduledCreditLineManifest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
