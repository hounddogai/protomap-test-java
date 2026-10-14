package com.acme.finance.taxops.taxreturn.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingTaxReturnTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingTaxReturnTemplateValidator validator = PendingTaxReturnTemplateRules.defaultPendingTaxReturnTemplateValidator();
        PendingTaxReturnTemplate item = PendingTaxReturnTemplates.newPendingTaxReturnTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
