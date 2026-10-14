package com.acme.finance.regreport.template.templatenotice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PrimaryTemplateNoticeEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryTemplateNoticeEngine engine = PrimaryTemplateNoticeEngines.defaultPrimaryTemplateNoticeEngine(Flags.newRegistry());
        PrimaryTemplateNotice item = PrimaryTemplateNotices.newPrimaryTemplateNotice("code-410", "label-334");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
