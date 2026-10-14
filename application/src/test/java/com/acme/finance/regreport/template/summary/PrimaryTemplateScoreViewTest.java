package com.acme.finance.regreport.template.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryTemplateScoreViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryTemplateScore item = PrimaryTemplateScores.newPrimaryTemplateScore("code-112", "title-240");
        PrimaryTemplateScoreView view = PrimaryTemplateScoreViews.toPrimaryTemplateScoreView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryTemplateScoreViews.toPrimaryTemplateScoreViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
