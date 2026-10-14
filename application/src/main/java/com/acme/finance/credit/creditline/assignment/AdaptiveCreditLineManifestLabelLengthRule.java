package com.acme.finance.credit.creditline.assignment;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveCreditLineManifestLabelLengthRule(int maxLength) implements AdaptiveCreditLineManifestRule {
    @Override
    public List<String> check(AdaptiveCreditLineManifest item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
