package com.acme.finance.taxops.nexus.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingNexusTemplateViews {
    private PendingNexusTemplateViews() {}

    public static PendingNexusTemplateView toPendingNexusTemplateView(PendingNexusTemplate item) {
        return new PendingNexusTemplateView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingNexusTemplateView> toPendingNexusTemplateViews(List<PendingNexusTemplate> items) {
        List<PendingNexusTemplateView> views = new ArrayList<>();
        for (PendingNexusTemplate item : items) {
            views.add(toPendingNexusTemplateView(item));
        }
        return views;
    }

    public static double sumPendingNexusTemplateView(PendingNexusTemplateView view) {
        double parsedCeiling = Double.parseDouble(view.ceilingText());
        int parsedPriority = Integer.parseInt(view.priorityText());
        double parsedMargin = Double.parseDouble(view.marginText());
        return parsedCeiling + (double) parsedPriority + parsedMargin;
    }
}
