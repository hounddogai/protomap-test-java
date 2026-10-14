package com.acme.finance.credit.exposure.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ExposureAuditViews {
    private ExposureAuditViews() {}

    public static ExposureAuditView toExposureAuditView(ExposureAudit item) {
        return new ExposureAuditView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                item.getReviewer(),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                item.getExternalRef(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ExposureAuditView> toExposureAuditViews(List<ExposureAudit> items) {
        List<ExposureAuditView> views = new ArrayList<>();
        for (ExposureAudit item : items) {
            views.add(toExposureAuditView(item));
        }
        return views;
    }

    public static double sumExposureAuditView(ExposureAuditView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        double parsedDiscount = Double.parseDouble(view.discountText());
        double parsedRate = Double.parseDouble(view.rate());
        return parsedApprovalLimit + parsedDiscount + parsedRate;
    }
}
