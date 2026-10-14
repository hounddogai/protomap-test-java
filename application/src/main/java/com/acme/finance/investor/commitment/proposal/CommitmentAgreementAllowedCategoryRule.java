package com.acme.finance.investor.commitment.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CommitmentAgreementAllowedCategoryRule(List<String> allowed) implements CommitmentAgreementRule {
    @Override
    public List<String> check(CommitmentAgreement item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCategory()))) {
            return new ArrayList<>(List.of(String.format("category %s is out of range", item.getCategory())));
        }
        return new ArrayList<>();
    }
}
