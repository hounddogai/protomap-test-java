package com.acme.finance.taxops.filing.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FilingAuditViews {
    private FilingAuditViews() {}

    public static FilingAuditView toFilingAuditView(FilingAudit item) {
        return new FilingAuditView(
                item.getCode(),
                item.getTitle(),
                item.getGlAccount(),
                Text.truncate(item.getNotes(), 80),
                Integer.toString(item.getPriority()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FilingAuditView> toFilingAuditViews(List<FilingAudit> items) {
        List<FilingAuditView> views = new ArrayList<>();
        for (FilingAudit item : items) {
            views.add(toFilingAuditView(item));
        }
        return views;
    }

    public static double sumFilingAuditView(FilingAuditView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        return (double) parsedPriority;
    }
}
