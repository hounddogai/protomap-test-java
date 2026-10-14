package com.acme.finance.regreport.submission.request;

import java.util.ArrayList;
import java.util.List;

public record SubmissionRequestRequiredCounterpartyRule(String message) implements SubmissionRequestRule {
    @Override
    public List<String> check(SubmissionRequest item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
