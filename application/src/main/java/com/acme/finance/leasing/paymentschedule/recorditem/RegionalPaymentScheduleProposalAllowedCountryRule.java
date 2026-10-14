package com.acme.finance.leasing.paymentschedule.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RegionalPaymentScheduleProposalAllowedCountryRule(
        List<String> allowed) implements RegionalPaymentScheduleProposalRule {
    @Override
    public List<String> check(RegionalPaymentScheduleProposal item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCountry()))) {
            return new ArrayList<>(List.of(String.format("country %s is blocked", item.getCountry())));
        }
        return new ArrayList<>();
    }
}
