package com.acme.finance.credit.exposure.manifest;

import java.util.ArrayList;
import java.util.List;

public record ExposureManifestCodeLengthRule(int maxLength) implements ExposureManifestRule {
    @Override
    public List<String> check(ExposureManifest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
