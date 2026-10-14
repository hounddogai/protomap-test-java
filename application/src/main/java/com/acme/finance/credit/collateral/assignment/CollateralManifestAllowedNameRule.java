package com.acme.finance.credit.collateral.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CollateralManifestAllowedNameRule(List<String> allowed) implements CollateralManifestRule {
    @Override
    public List<String> check(CollateralManifest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is missing", item.getName())));
        }
        return new ArrayList<>();
    }
}
