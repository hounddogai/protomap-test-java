package com.acme.finance.ops.investorctl;

import com.acme.finance.investor.capitalcall.tier.CapitalCallTier;
import com.acme.finance.investor.capitalcall.tier.CapitalCallTierManager;
import com.acme.finance.investor.capitalcall.tier.CapitalCallTierReport;
import com.acme.finance.investor.capitalcall.tier.CapitalCallTierReports;
import com.acme.finance.investor.capitalcall.tier.CapitalCallTierStore;
import com.acme.finance.investor.capitalcall.tier.CapitalCallTierStores;
import com.acme.finance.investor.capitalcall.tier.CapitalCallTierWorkflows;
import com.acme.finance.investor.capitalcall.tier.CapitalCallTiers;
import com.acme.finance.investor.fund.metric.FundScore;
import com.acme.finance.investor.fund.metric.FundScoreReport;
import com.acme.finance.investor.fund.metric.FundScoreReports;
import com.acme.finance.investor.fund.metric.FundScoreService;
import com.acme.finance.investor.fund.metric.FundScoreStore;
import com.acme.finance.investor.fund.metric.FundScoreStores;
import com.acme.finance.investor.fund.metric.FundScoreWorkflows;
import com.acme.finance.investor.fund.metric.FundScores;
import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.Clocks;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.BooleanSupplier;

/** Command investorctl runs investor's jobs against sample data. */
public final class InvestorCtl {
    private InvestorCtl() {}

    public static void main(String[] args) {
        Clock clock = Clocks.system();
        Map<String, BooleanSupplier> commands = new LinkedHashMap<>();
        commands.put("capital-call-tier", () -> {
            CapitalCallTierStore store = CapitalCallTierStores.newMemoryCapitalCallTierStore();
            for (int index = 0; index < 7; index++) {
                store.save(
                        CapitalCallTiers.newCapitalCallTier(
                                String.format("capital-call-tier-%s", index),
                                String.format("Sample capital call tier %s", index)));
            }
            CapitalCallTierManager flow = CapitalCallTierWorkflows.newCapitalCallTierManager(store, clock);
            try {
                flow.open("capital-call-tier-0");
            } catch (RuntimeException failure) {
                return false;
            }
            List<CapitalCallTier> items = store.list();
            CapitalCallTierReport report = CapitalCallTierReports.buildCapitalCallTierReport("Capital Call Tier", items, clock);
            System.out.println(report.render());
            return flow.sweep((int) (System.currentTimeMillis() / 1000L)) >= 0;
        });
        commands.put("fund-score", () -> {
            FundScoreStore store = FundScoreStores.newMemoryFundScoreStore();
            for (int index = 0; index < 10; index++) {
                store.save(
                        FundScores.newFundScore(
                                String.format("fund-score-%s", index),
                                String.format("Sample fund score %s", index)));
            }
            FundScoreService flow = FundScoreWorkflows.newFundScoreService(store, clock);
            try {
                flow.start("fund-score-0");
            } catch (RuntimeException failure) {
                return false;
            }
            List<FundScore> items = store.list();
            FundScoreReport report = FundScoreReports.buildFundScoreReport("Fund Score", items, clock);
            System.out.println(report.render());
            return flow.reviewStale((int) (System.currentTimeMillis() / 1000L)) >= 0;
        });
        int failed = 0;
        for (Map.Entry<String, BooleanSupplier> entryValue : new TreeMap<>(commands).entrySet()) {
            String name = entryValue.getKey();
            BooleanSupplier command = entryValue.getValue();
            if (!command.getAsBoolean()) {
                System.out.println(String.format("%s failed", name));
                failed++;
            }
        }
        if (failed > 0) {
            System.exit(1);
        }
    }
}
