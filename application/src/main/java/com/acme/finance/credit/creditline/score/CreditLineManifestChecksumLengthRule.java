package com.acme.finance.credit.creditline.score;

import java.util.ArrayList;
import java.util.List;

public record CreditLineManifestChecksumLengthRule(int maxLength) implements CreditLineManifestRule {
    @Override
    public List<String> check(CreditLineManifest item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
