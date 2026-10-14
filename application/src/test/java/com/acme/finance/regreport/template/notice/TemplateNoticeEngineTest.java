package com.acme.finance.regreport.template.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TemplateNoticeEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TemplateNoticeEngine engine = TemplateNoticeEngines.defaultTemplateNoticeEngine(Flags.newRegistry());
        TemplateNotice item = TemplateNotices.newTemplateNotice("code-810", "title-279");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
