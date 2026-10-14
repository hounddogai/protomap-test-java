package com.acme.finance.credit.exposure.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RegionalExposureManifestAllowedCodeRule(List<String> allowed) implements RegionalExposureManifestRule {
    @Override
    public List<String> check(RegionalExposureManifest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is below minimum", item.getCode())));
        }
        return new ArrayList<>();
    }
}
