package com.acme.finance.revrec.contract.contractagreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ContractPreferenceViews {
    private ContractPreferenceViews() {}

    public static ContractPreferenceView toContractPreferenceView(ContractPreference item) {
        return new ContractPreferenceView(
                Text.truncate(item.getCode(), 120),
                item.getTitle(),
                Text.truncate(item.getUnit(), 40),
                item.getCountry(),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ContractPreferenceView> toContractPreferenceViews(List<ContractPreference> items) {
        List<ContractPreferenceView> views = new ArrayList<>();
        for (ContractPreference item : items) {
            views.add(toContractPreferenceView(item));
        }
        return views;
    }

    public static double sumContractPreferenceView(ContractPreferenceView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return (double) parsedValueDate;
    }
}
