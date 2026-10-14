package com.acme.finance.cashmgmt.bankstatement.snapshot;

import com.acme.finance.cashmgmt.liquidity.request.LiquidityRequestPolicies;
import com.acme.finance.cashmgmt.liquidity.request.LiquidityRollup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BankStatementExceptionFromRollupBridge {
    private BankStatementExceptionFromRollupBridge() {}

    public static Map<String, Double> summarizeLiquidityRollupsForException(List<LiquidityRollup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LiquidityRollup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<BankStatementException> deriveBankStatementExceptionsFromRollup(List<LiquidityRollup> items) {
        List<BankStatementException> out = new ArrayList<>();
        for (LiquidityRollup item : items) {
            BankStatementException derived = BankStatementExceptions.newBankStatementException(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileBankStatementException(BankStatementException item) {
        return LiquidityRequestPolicies.liquidityRequestBucket(item.measuredValue());
    }
}
