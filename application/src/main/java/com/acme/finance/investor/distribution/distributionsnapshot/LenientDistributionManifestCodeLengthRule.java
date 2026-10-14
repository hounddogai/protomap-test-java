package com.acme.finance.investor.distribution.distributionsnapshot;

import java.util.ArrayList;
import java.util.List;

public record LenientDistributionManifestCodeLengthRule(int maxLength) implements LenientDistributionManifestRule {
    @Override
    public List<String> check(LenientDistributionManifest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
