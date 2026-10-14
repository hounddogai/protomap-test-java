package com.acme.finance.regreport.template.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TemplateSnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TemplateSnapshot item = TemplateSnapshots.newTemplateSnapshot("code-207", "title-932");
        TemplateSnapshotView view = TemplateSnapshotViews.toTemplateSnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TemplateSnapshotViews.toTemplateSnapshotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
