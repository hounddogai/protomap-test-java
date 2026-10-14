package com.acme.finance.revrec.contract.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ContractBundleViews {
    private ContractBundleViews() {}

    public static ContractBundleView toContractBundleView(ContractBundle item) {
        return new ContractBundleView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getName(), 64),
                Integer.toString(item.getRevision()),
                String.valueOf(item.isActive()),
                item.getTimezone(),
                Text.truncate(item.getPhone(), 64),
                item.getCurrency(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ContractBundleView> toContractBundleViews(List<ContractBundle> items) {
        List<ContractBundleView> views = new ArrayList<>();
        for (ContractBundle item : items) {
            views.add(toContractBundleView(item));
        }
        return views;
    }

    public static double sumContractBundleView(ContractBundleView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        return (double) parsedRevision;
    }
}
