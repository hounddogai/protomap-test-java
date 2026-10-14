package com.acme.finance.revrec.contract.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ContractTemplateViews {
    private ContractTemplateViews() {}

    public static ContractTemplateView toContractTemplateView(ContractTemplate item) {
        return new ContractTemplateView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Text.truncate(item.getReviewer(), 40),
                Text.truncate(item.getLedgerCode(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ContractTemplateView> toContractTemplateViews(List<ContractTemplate> items) {
        List<ContractTemplateView> views = new ArrayList<>();
        for (ContractTemplate item : items) {
            views.add(toContractTemplateView(item));
        }
        return views;
    }

    public static double sumContractTemplateView(ContractTemplateView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return parsedInterestRate;
    }
}
