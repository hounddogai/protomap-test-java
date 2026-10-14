package com.acme.finance.taxops.provision.schedule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ProvisionAgreementViews {
    private ProvisionAgreementViews() {}

    public static ProvisionAgreementView toProvisionAgreementView(ProvisionAgreement item) {
        return new ProvisionAgreementView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getName(), 64),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getQuantity()),
                item.getCostCenter(),
                Integer.toString(item.getCreatedAt()),
                Text.truncate(item.getSummary(), 40),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ProvisionAgreementView> toProvisionAgreementViews(List<ProvisionAgreement> items) {
        List<ProvisionAgreementView> views = new ArrayList<>();
        for (ProvisionAgreement item : items) {
            views.add(toProvisionAgreementView(item));
        }
        return views;
    }

    public static double sumProvisionAgreementView(ProvisionAgreementView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        int parsedQuantity = Integer.parseInt(view.quantity());
        return parsedFloorValue + (double) parsedEndsAt + (double) parsedQuantity;
    }
}
