package com.acme.finance.regreport.template.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TemplateProposalEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TemplateProposalEngine engine = TemplateProposalEngines.defaultTemplateProposalEngine(Flags.newRegistry());
        TemplateProposal item = TemplateProposals.newTemplateProposal("code-393", "label-56");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
