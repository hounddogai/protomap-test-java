package com.acme.finance.investor.distribution.distributionsnapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LenientDistributionManifestAllowedCodeRule(
        List<String> allowed) implements LenientDistributionManifestRule {
    @Override
    public List<String> check(LenientDistributionManifest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is below minimum", item.getCode())));
        }
        return new ArrayList<>();
    }
}
