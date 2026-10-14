package com.acme.finance.revrec.contract.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ContractOverrideViews {
    private ContractOverrideViews() {}

    public static ContractOverrideView toContractOverrideView(ContractOverride item) {
        return new ContractOverrideView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getName(), 80),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ContractOverrideView> toContractOverrideViews(List<ContractOverride> items) {
        List<ContractOverrideView> views = new ArrayList<>();
        for (ContractOverride item : items) {
            views.add(toContractOverrideView(item));
        }
        return views;
    }

    public static double sumContractOverrideView(ContractOverrideView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedMinimum = Double.parseDouble(view.minimumText());
        return (double) parsedQuantity + parsedExposure + parsedMinimum;
    }
}
