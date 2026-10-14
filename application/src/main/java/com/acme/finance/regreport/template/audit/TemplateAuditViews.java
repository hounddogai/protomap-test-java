package com.acme.finance.regreport.template.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TemplateAuditViews {
    private TemplateAuditViews() {}

    public static TemplateAuditView toTemplateAuditView(TemplateAudit item) {
        return new TemplateAuditView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getUpdatedAt()),
                item.getLocale(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TemplateAuditView> toTemplateAuditViews(List<TemplateAudit> items) {
        List<TemplateAuditView> views = new ArrayList<>();
        for (TemplateAudit item : items) {
            views.add(toTemplateAuditView(item));
        }
        return views;
    }

    public static double sumTemplateAuditView(TemplateAuditView view) {
        double parsedRate = Double.parseDouble(view.rateText());
        int parsedAttempts = Integer.parseInt(view.attempts());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return parsedRate + (double) parsedAttempts + (double) parsedUpdatedAt;
    }
}
