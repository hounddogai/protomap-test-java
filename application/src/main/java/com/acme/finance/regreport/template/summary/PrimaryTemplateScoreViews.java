package com.acme.finance.regreport.template.summary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryTemplateScoreViews {
    private PrimaryTemplateScoreViews() {}

    public static PrimaryTemplateScoreView toPrimaryTemplateScoreView(PrimaryTemplateScore item) {
        return new PrimaryTemplateScoreView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getLabel(), 64),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.isVisible()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryTemplateScoreView> toPrimaryTemplateScoreViews(List<PrimaryTemplateScore> items) {
        List<PrimaryTemplateScoreView> views = new ArrayList<>();
        for (PrimaryTemplateScore item : items) {
            views.add(toPrimaryTemplateScoreView(item));
        }
        return views;
    }

    public static double sumPrimaryTemplateScoreView(PrimaryTemplateScoreView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return (double) parsedExpiresAt;
    }
}
