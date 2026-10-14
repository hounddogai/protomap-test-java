package com.acme.finance.ops.cashmgmtctl;

import com.acme.finance.cashmgmt.cashposition.rule.CashPositionBundle;
import com.acme.finance.cashmgmt.cashposition.rule.CashPositionBundleManager;
import com.acme.finance.cashmgmt.cashposition.rule.CashPositionBundleReport;
import com.acme.finance.cashmgmt.cashposition.rule.CashPositionBundleReports;
import com.acme.finance.cashmgmt.cashposition.rule.CashPositionBundleStore;
import com.acme.finance.cashmgmt.cashposition.rule.CashPositionBundleStores;
import com.acme.finance.cashmgmt.cashposition.rule.CashPositionBundleWorkflows;
import com.acme.finance.cashmgmt.cashposition.rule.CashPositionBundles;
import com.acme.finance.cashmgmt.forecast.summary.ForecastSummaries;
import com.acme.finance.cashmgmt.forecast.summary.ForecastSummary;
import com.acme.finance.cashmgmt.forecast.summary.ForecastSummaryReport;
import com.acme.finance.cashmgmt.forecast.summary.ForecastSummaryReports;
import com.acme.finance.cashmgmt.forecast.summary.ForecastSummaryStore;
import com.acme.finance.cashmgmt.forecast.summary.ForecastSummaryStores;
import com.acme.finance.cashmgmt.forecast.summary.ForecastSummaryWorkflow;
import com.acme.finance.cashmgmt.forecast.summary.ForecastSummaryWorkflows;
import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.Clocks;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.function.BooleanSupplier;

/** Command cashmgmtctl runs cashmgmt's jobs against sample data. */
public final class CashmgmtCtl {
    private CashmgmtCtl() {}

    public static void main(String[] args) {
        Clock clock = Clocks.system();
        Map<String, BooleanSupplier> commands = new LinkedHashMap<>();
        commands.put("cash-position-bundle", () -> {
            CashPositionBundleStore store = CashPositionBundleStores.newMemoryCashPositionBundleStore();
            for (int index = 0; index < 4; index++) {
                store.save(
                        CashPositionBundles.newCashPositionBundle(
                                String.format("cash-position-bundle-%s", index),
                                String.format("Sample cash position bundle %s", index)));
            }
            CashPositionBundleManager flow = CashPositionBundleWorkflows.newCashPositionBundleManager(store, clock);
            try {
                flow.open("cash-position-bundle-0");
            } catch (RuntimeException failure) {
                return false;
            }
            List<CashPositionBundle> items = store.list();
            CashPositionBundleReport report = CashPositionBundleReports.buildCashPositionBundleReport("Cash Position Bundle", items, clock);
            System.out.println(report.render());
            return flow.audit((int) (System.currentTimeMillis() / 1000L)) >= 0;
        });
        commands.put("forecast-summary", () -> {
            ForecastSummaryStore store = ForecastSummaryStores.newMemoryForecastSummaryStore();
            for (int index = 0; index < 9; index++) {
                store.save(
                        ForecastSummaries.newForecastSummary(
                                String.format("forecast-summary-%s", index),
                                String.format("Sample forecast summary %s", index)));
            }
            ForecastSummaryWorkflow flow = ForecastSummaryWorkflows.newForecastSummaryWorkflow(store, clock);
            try {
                flow.open("forecast-summary-0");
            } catch (RuntimeException failure) {
                return false;
            }
            List<ForecastSummary> items = store.list();
            ForecastSummaryReport report = ForecastSummaryReports.buildForecastSummaryReport("Forecast Summary", items, clock);
            System.out.println(report.render());
            return flow.sweep((int) (System.currentTimeMillis() / 1000L)) >= 0;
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
