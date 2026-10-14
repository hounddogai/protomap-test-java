package com.acme.finance.credit.covenant.cycle;

import java.util.ArrayList;
import java.util.List;

public record CovenantManifestNameLengthRule(int maxLength) implements CovenantManifestRule {
    @Override
    public List<String> check(CovenantManifest item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
