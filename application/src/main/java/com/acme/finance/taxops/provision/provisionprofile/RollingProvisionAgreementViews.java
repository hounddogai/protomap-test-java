package com.acme.finance.taxops.provision.provisionprofile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingProvisionAgreementViews {
    private RollingProvisionAgreementViews() {}

    public static RollingProvisionAgreementView toRollingProvisionAgreementView(RollingProvisionAgreement item) {
        return new RollingProvisionAgreementView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                item.getTimezone(),
                Text.truncate(item.getNotes(), 120),
                item.getLabel(),
                Integer.toString(item.getTenorDays()),
                String.valueOf(item.isApproved()),
                item.getRegion(),
                String.valueOf(item.isVisible()),
                Text.truncate(item.getTitle(), 64),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingProvisionAgreementView> toRollingProvisionAgreementViews(List<RollingProvisionAgreement> items) {
        List<RollingProvisionAgreementView> views = new ArrayList<>();
        for (RollingProvisionAgreement item : items) {
            views.add(toRollingProvisionAgreementView(item));
        }
        return views;
    }

    public static double sumRollingProvisionAgreementView(RollingProvisionAgreementView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        double parsedBudget = Double.parseDouble(view.budgetText());
        return (double) parsedTenorDays + parsedBudget;
    }
}
