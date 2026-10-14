package com.acme.finance.regreport.validation.mapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RegionalValidationSegmentAllowedOwnerIdRule(
        List<String> allowed) implements RegionalValidationSegmentRule {
    @Override
    public List<String> check(RegionalValidationSegment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getOwnerId()))) {
            return new ArrayList<>(List.of(String.format("owner id %s is below minimum", item.getOwnerId())));
        }
        return new ArrayList<>();
    }
}
