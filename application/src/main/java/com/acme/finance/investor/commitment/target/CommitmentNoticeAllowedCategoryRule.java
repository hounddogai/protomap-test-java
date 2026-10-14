package com.acme.finance.investor.commitment.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CommitmentNoticeAllowedCategoryRule(List<String> allowed) implements CommitmentNoticeRule {
    @Override
    public List<String> check(CommitmentNotice item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCategory()))) {
            return new ArrayList<>(List.of(String.format("category %s is stale", item.getCategory())));
        }
        return new ArrayList<>();
    }
}
