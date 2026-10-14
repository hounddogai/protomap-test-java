package com.acme.finance.revrec.contract.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ContractProfileViews {
    private ContractProfileViews() {}

    public static ContractProfileView toContractProfileView(ContractProfile item) {
        return new ContractProfileView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getPriority()),
                Integer.toString(item.getGraceDays()),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Text.truncate(item.getChecksum(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ContractProfileView> toContractProfileViews(List<ContractProfile> items) {
        List<ContractProfileView> views = new ArrayList<>();
        for (ContractProfile item : items) {
            views.add(toContractProfileView(item));
        }
        return views;
    }

    public static double sumContractProfileView(ContractProfileView view) {
        double parsedRate = Double.parseDouble(view.rateText());
        double parsedPrincipal = Double.parseDouble(view.principal());
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        return parsedRate + parsedPrincipal + parsedInterestRate;
    }
}
