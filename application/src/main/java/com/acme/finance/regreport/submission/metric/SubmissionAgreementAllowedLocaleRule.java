package com.acme.finance.regreport.submission.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SubmissionAgreementAllowedLocaleRule(List<String> allowed) implements SubmissionAgreementRule {
    @Override
    public List<String> check(SubmissionAgreement item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLocale()))) {
            return new ArrayList<>(List.of(String.format("locale %s is below minimum", item.getLocale())));
        }
        return new ArrayList<>();
    }
}
