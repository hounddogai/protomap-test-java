package com.acme.finance.regreport.template.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TemplateProposalViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TemplateProposal item = TemplateProposals.newTemplateProposal("code-393", "label-56");
        TemplateProposalView view = TemplateProposalViews.toTemplateProposalView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TemplateProposalViews.toTemplateProposalViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
