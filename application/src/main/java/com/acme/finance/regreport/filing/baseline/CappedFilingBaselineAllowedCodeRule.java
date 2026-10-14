package com.acme.finance.regreport.filing.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CappedFilingBaselineAllowedCodeRule(List<String> allowed) implements CappedFilingBaselineRule {
    @Override
    public List<String> check(CappedFilingBaseline item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is above maximum", item.getCode())));
        }
        return new ArrayList<>();
    }
}
