package com.acme.finance.credit.creditline.lineassignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LenientCreditLineAssignmentAllowedCounterpartyRule(
        List<String> allowed) implements LenientCreditLineAssignmentRule {
    @Override
    public List<String> check(LenientCreditLineAssignment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCounterparty()))) {
            return new ArrayList<>(List.of(String.format("counterparty %s is too long", item.getCounterparty())));
        }
        return new ArrayList<>();
    }
}
