package com.acme.finance.regreport.template.templatenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateAgreementTest {
    @Test
    void startsInPlanned() {
        TemplateAgreement item = TemplateAgreements.newTemplateAgreement("code-525", "label-718");
        assertEquals(TemplateAgreementStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        TemplateAgreement item = TemplateAgreements.newTemplateAgreement("code-525", "label-718");
        try {
            item.moveTo(TemplateAgreementStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TemplateAgreementStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        TemplateAgreement item = TemplateAgreements.newTemplateAgreement("code-525", "label-718");
        item.setStatus(TemplateAgreementStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TemplateAgreementStatus.PLANNED), "move");
    }
}
