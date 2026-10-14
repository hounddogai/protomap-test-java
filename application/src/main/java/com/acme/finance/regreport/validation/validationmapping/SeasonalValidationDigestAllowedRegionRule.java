package com.acme.finance.regreport.validation.validationmapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SeasonalValidationDigestAllowedRegionRule(List<String> allowed) implements SeasonalValidationDigestRule {
    @Override
    public List<String> check(SeasonalValidationDigest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getRegion()))) {
            return new ArrayList<>(List.of(String.format("region %s is missing", item.getRegion())));
        }
        return new ArrayList<>();
    }
}
