package com.acme.finance.credit.exposure.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CappedExposureRecordAllowedDescriptionRule(List<String> allowed) implements CappedExposureRecordRule {
    @Override
    public List<String> check(CappedExposureRecord item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getDescription()))) {
            return new ArrayList<>(List.of(String.format("description %s is above maximum", item.getDescription())));
        }
        return new ArrayList<>();
    }
}
