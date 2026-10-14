package com.acme.finance.credit.exposure.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ExposureAllocationAllowedContactEmailRule(List<String> allowed) implements ExposureAllocationRule {
    @Override
    public List<String> check(ExposureAllocation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getContactEmail()))) {
            return new ArrayList<>(List.of(String.format("contact email %s is not allowed", item.getContactEmail())));
        }
        return new ArrayList<>();
    }
}
