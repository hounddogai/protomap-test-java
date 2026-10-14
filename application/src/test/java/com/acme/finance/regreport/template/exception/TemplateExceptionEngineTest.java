package com.acme.finance.regreport.template.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TemplateExceptionEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TemplateExceptionEngine engine = TemplateExceptionEngines.defaultTemplateExceptionEngine(Flags.newRegistry());
        TemplateException item = TemplateExceptions.newTemplateException("code-948", "title-24");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
