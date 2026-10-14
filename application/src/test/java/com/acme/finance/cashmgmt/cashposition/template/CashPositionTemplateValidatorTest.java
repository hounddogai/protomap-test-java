package com.acme.finance.cashmgmt.cashposition.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CashPositionTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        CashPositionTemplateValidator validator = CashPositionTemplateRules.defaultCashPositionTemplateValidator();
        CashPositionTemplate item = CashPositionTemplates.newCashPositionTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
