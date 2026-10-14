package com.acme.finance.fpna.variance.variancegroup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PrimaryVarianceGroupAllowedExternalRefRule(List<String> allowed) implements PrimaryVarianceGroupRule {
    @Override
    public List<String> check(PrimaryVarianceGroup item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getExternalRef()))) {
            return new ArrayList<>(List.of(String.format("external ref %s is not allowed", item.getExternalRef())));
        }
        return new ArrayList<>();
    }
}
