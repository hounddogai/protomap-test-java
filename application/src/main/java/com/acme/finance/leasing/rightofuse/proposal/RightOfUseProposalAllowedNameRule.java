package com.acme.finance.leasing.rightofuse.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RightOfUseProposalAllowedNameRule(List<String> allowed) implements RightOfUseProposalRule {
    @Override
    public List<String> check(RightOfUseProposal item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is stale", item.getName())));
        }
        return new ArrayList<>();
    }
}
