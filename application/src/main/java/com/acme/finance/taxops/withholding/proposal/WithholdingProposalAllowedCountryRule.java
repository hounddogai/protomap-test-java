package com.acme.finance.taxops.withholding.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record WithholdingProposalAllowedCountryRule(List<String> allowed) implements WithholdingProposalRule {
    @Override
    public List<String> check(WithholdingProposal item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCountry()))) {
            return new ArrayList<>(List.of(String.format("country %s is stale", item.getCountry())));
        }
        return new ArrayList<>();
    }
}
