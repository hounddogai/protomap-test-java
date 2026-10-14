package com.acme.finance.credit.limitbreach.breachagreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualLimitBreachAgreementViews {
    private ManualLimitBreachAgreementViews() {}

    public static ManualLimitBreachAgreementView toManualLimitBreachAgreementView(ManualLimitBreachAgreement item) {
        return new ManualLimitBreachAgreementView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                item.getCostCenter(),
                Integer.toString(item.getCapacity()),
                Text.truncate(item.getLocale(), 40),
                item.getPhone(),
                Integer.toString(item.getRevision()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualLimitBreachAgreementView> toManualLimitBreachAgreementViews(List<ManualLimitBreachAgreement> items) {
        List<ManualLimitBreachAgreementView> views = new ArrayList<>();
        for (ManualLimitBreachAgreement item : items) {
            views.add(toManualLimitBreachAgreementView(item));
        }
        return views;
    }

    public static double sumManualLimitBreachAgreementView(ManualLimitBreachAgreementView view) {
        int parsedCapacity = Integer.parseInt(view.capacityText());
        int parsedRevision = Integer.parseInt(view.revision());
        return (double) parsedCapacity + (double) parsedRevision;
    }
}
