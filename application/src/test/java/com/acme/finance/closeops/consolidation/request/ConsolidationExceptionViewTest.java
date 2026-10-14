package com.acme.finance.closeops.consolidation.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ConsolidationExceptionViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ConsolidationException item = ConsolidationExceptions.newConsolidationException("code-625", "label-130");
        ConsolidationExceptionView view = ConsolidationExceptionViews.toConsolidationExceptionView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ConsolidationExceptionViews.toConsolidationExceptionViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
