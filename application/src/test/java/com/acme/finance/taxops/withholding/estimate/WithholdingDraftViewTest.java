package com.acme.finance.taxops.withholding.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WithholdingDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WithholdingDraft item = WithholdingDrafts.newWithholdingDraft("code-946", "title-20");
        WithholdingDraftView view = WithholdingDraftViews.toWithholdingDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WithholdingDraftViews.toWithholdingDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
