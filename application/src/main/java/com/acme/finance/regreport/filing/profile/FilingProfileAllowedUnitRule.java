package com.acme.finance.regreport.filing.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FilingProfileAllowedUnitRule(List<String> allowed) implements FilingProfileRule {
    @Override
    public List<String> check(FilingProfile item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getUnit()))) {
            return new ArrayList<>(List.of(String.format("unit %s is out of range", item.getUnit())));
        }
        return new ArrayList<>();
    }
}
