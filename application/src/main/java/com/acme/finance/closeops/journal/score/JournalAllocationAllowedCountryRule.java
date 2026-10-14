package com.acme.finance.closeops.journal.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record JournalAllocationAllowedCountryRule(List<String> allowed) implements JournalAllocationRule {
    @Override
    public List<String> check(JournalAllocation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCountry()))) {
            return new ArrayList<>(List.of(String.format("country %s is inconsistent", item.getCountry())));
        }
        return new ArrayList<>();
    }
}
