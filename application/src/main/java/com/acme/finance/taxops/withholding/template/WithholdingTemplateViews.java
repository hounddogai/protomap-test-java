package com.acme.finance.taxops.withholding.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WithholdingTemplateViews {
    private WithholdingTemplateViews() {}

    public static WithholdingTemplateView toWithholdingTemplateView(WithholdingTemplate item) {
        return new WithholdingTemplateView(
                item.getCode(),
                item.getName(),
                item.getCostCenter(),
                Text.truncate(item.getSegment(), 80),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WithholdingTemplateView> toWithholdingTemplateViews(List<WithholdingTemplate> items) {
        List<WithholdingTemplateView> views = new ArrayList<>();
        for (WithholdingTemplate item : items) {
            views.add(toWithholdingTemplateView(item));
        }
        return views;
    }

    public static double sumWithholdingTemplateView(WithholdingTemplateView view) {
        double parsedCeiling = Double.parseDouble(view.ceilingText());
        double parsedAmount = Double.parseDouble(view.amount());
        double parsedScore = Double.parseDouble(view.score());
        return parsedCeiling + parsedAmount + parsedScore;
    }
}
