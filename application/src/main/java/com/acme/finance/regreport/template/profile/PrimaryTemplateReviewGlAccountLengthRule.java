package com.acme.finance.regreport.template.profile;

import java.util.ArrayList;
import java.util.List;

public record PrimaryTemplateReviewGlAccountLengthRule(int maxLength) implements PrimaryTemplateReviewRule {
    @Override
    public List<String> check(PrimaryTemplateReview item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
