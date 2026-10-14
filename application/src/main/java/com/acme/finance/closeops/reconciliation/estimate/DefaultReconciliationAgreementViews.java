package com.acme.finance.closeops.reconciliation.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultReconciliationAgreementViews {
    private DefaultReconciliationAgreementViews() {}

    public static DefaultReconciliationAgreementView toDefaultReconciliationAgreementView(DefaultReconciliationAgreement item) {
        return new DefaultReconciliationAgreementView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getExpiresAt()),
                Text.truncate(item.getCategory(), 64),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Text.truncate(item.getTitle(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultReconciliationAgreementView> toDefaultReconciliationAgreementViews(List<DefaultReconciliationAgreement> items) {
        List<DefaultReconciliationAgreementView> views = new ArrayList<>();
        for (DefaultReconciliationAgreement item : items) {
            views.add(toDefaultReconciliationAgreementView(item));
        }
        return views;
    }

    public static double sumDefaultReconciliationAgreementView(DefaultReconciliationAgreementView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return parsedApprovalLimit + (double) parsedExpiresAt + parsedFxRate;
    }
}
