package com.acme.finance.leasing.lease.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LeaseTemplateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LeaseTemplate item = LeaseTemplates.newLeaseTemplate("code-265", "name-929");
        LeaseTemplateView view = LeaseTemplateViews.toLeaseTemplateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LeaseTemplateViews.toLeaseTemplateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
