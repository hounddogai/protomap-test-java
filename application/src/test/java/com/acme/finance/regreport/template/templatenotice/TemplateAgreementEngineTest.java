package com.acme.finance.regreport.template.templatenotice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateAgreementEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TemplateAgreementEngine engine = TemplateAgreementEngines.defaultTemplateAgreementEngine();
        TemplateAgreement item = TemplateAgreements.newTemplateAgreement("code-525", "label-718");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
