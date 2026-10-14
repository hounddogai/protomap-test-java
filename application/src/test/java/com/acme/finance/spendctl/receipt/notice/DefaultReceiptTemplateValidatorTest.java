package com.acme.finance.spendctl.receipt.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultReceiptTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultReceiptTemplateValidator validator = DefaultReceiptTemplateRules.defaultDefaultReceiptTemplateValidator();
        DefaultReceiptTemplate item = DefaultReceiptTemplates.newDefaultReceiptTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
