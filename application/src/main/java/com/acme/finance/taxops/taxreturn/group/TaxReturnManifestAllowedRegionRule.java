package com.acme.finance.taxops.taxreturn.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TaxReturnManifestAllowedRegionRule(List<String> allowed) implements TaxReturnManifestRule {
    @Override
    public List<String> check(TaxReturnManifest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getRegion()))) {
            return new ArrayList<>(List.of(String.format("region %s is blocked", item.getRegion())));
        }
        return new ArrayList<>();
    }
}
