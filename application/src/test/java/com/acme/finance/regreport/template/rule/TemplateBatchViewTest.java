package com.acme.finance.regreport.template.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TemplateBatchViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TemplateBatch item = TemplateBatches.newTemplateBatch("code-840", "label-678");
        TemplateBatchView view = TemplateBatchViews.toTemplateBatchView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TemplateBatchViews.toTemplateBatchViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
