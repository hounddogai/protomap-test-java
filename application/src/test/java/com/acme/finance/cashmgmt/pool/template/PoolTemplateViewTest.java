package com.acme.finance.cashmgmt.pool.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PoolTemplateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PoolTemplate item = PoolTemplates.newPoolTemplate("code-485", "label-842");
        PoolTemplateView view = PoolTemplateViews.toPoolTemplateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PoolTemplateViews.toPoolTemplateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
