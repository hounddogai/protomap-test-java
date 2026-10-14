package com.acme.finance.taxops.taxlot.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TaxLotPreferenceAllowedTitleRule(List<String> allowed) implements TaxLotPreferenceRule {
    @Override
    public List<String> check(TaxLotPreference item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is below minimum", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
