package com.acme.finance.leasing.lease.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LeaseTemplateViews {
    private LeaseTemplateViews() {}

    public static LeaseTemplateView toLeaseTemplateView(LeaseTemplate item) {
        return new LeaseTemplateView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                item.getGlAccount(),
                item.getSource(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getWindowDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LeaseTemplateView> toLeaseTemplateViews(List<LeaseTemplate> items) {
        List<LeaseTemplateView> views = new ArrayList<>();
        for (LeaseTemplate item : items) {
            views.add(toLeaseTemplateView(item));
        }
        return views;
    }

    public static double sumLeaseTemplateView(LeaseTemplateView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        double parsedExposure = Double.parseDouble(view.exposure());
        return parsedApprovalLimit + parsedFxRate + parsedExposure;
    }
}
