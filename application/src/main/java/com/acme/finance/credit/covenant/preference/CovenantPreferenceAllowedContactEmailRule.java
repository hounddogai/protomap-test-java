package com.acme.finance.credit.covenant.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CovenantPreferenceAllowedContactEmailRule(List<String> allowed) implements CovenantPreferenceRule {
    @Override
    public List<String> check(CovenantPreference item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getContactEmail()))) {
            return new ArrayList<>(List.of(String.format("contact email %s is duplicated", item.getContactEmail())));
        }
        return new ArrayList<>();
    }
}
