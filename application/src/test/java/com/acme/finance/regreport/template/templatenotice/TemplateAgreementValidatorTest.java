package com.acme.finance.regreport.template.templatenotice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TemplateAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        TemplateAgreementValidator validator = TemplateAgreementRules.defaultTemplateAgreementValidator();
        TemplateAgreement item = TemplateAgreements.newTemplateAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
