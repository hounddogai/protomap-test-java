package com.acme.finance.credit.creditline.score;

import java.util.ArrayList;
import java.util.List;

public record CreditLineManifestCodeLengthRule(int maxLength) implements CreditLineManifestRule {
    @Override
    public List<String> check(CreditLineManifest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
