package com.acme.finance.regreport.filing.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FilingBundleAllowedDescriptionRule(List<String> allowed) implements FilingBundleRule {
    @Override
    public List<String> check(FilingBundle item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getDescription()))) {
            return new ArrayList<>(List.of(String.format("description %s is missing", item.getDescription())));
        }
        return new ArrayList<>();
    }
}
