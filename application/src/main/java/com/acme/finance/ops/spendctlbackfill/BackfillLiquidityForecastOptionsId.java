package com.acme.finance.ops.spendctlbackfill;

import com.acme.customers.v1.CustomerLifecycleServiceGrpc;
import com.acme.customers.v1.ExpireCustomerRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.payroll.v1.CountPayStubsRequest;
import com.acme.payroll.v1.PayStubQueryServiceGrpc;
import com.acme.treasury.v1.CompareLiquidityForecastOptionsRequest;
import com.acme.treasury.v1.LiquidityForecastCalculationServiceGrpc;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.treasury.v1.LiquidityForecastCalculationService/CompareLiquidityForecastOptions and hands what it keeps to the sink of its kind. */
final class BackfillLiquidityForecastOptionsId {
    private BackfillLiquidityForecastOptionsId() {}

    /** What the job keeps of each CompareLiquidityForecastOptions response. */
    record Row(String liquidityForecastId, String number, String currencyCode) {}

    /** Where the job hands each row. */
    interface Sink {
        void deliver(Row row);
    }

    /** Writes rows to acme.payroll.v1.PayStubQueryService. */
    static final class PayStubQuerySink implements Sink {
        private final PayStubQueryServiceGrpc.PayStubQueryServiceBlockingStub stub;

        PayStubQuerySink(ChannelRegistry channels) {
            this.stub = PayStubQueryServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.PayStubQueryService"));
        }

        @Override
        public void deliver(Row row) {
            stub.countPayStubs(CountPayStubsRequest.newBuilder()
                    .setFilter(CountPayStubsRequest.Filter.newBuilder().setOwnerId(row.number()).setRegion(row.liquidityForecastId()))
                    .setOrderBy(row.currencyCode())
                    .build());
        }
    }

    /** Writes rows to acme.customers.v1.CustomerLifecycleService. */
    static final class CustomerLifecycleSink implements Sink {
        private final CustomerLifecycleServiceGrpc.CustomerLifecycleServiceBlockingStub stub;

        CustomerLifecycleSink(ChannelRegistry channels) {
            this.stub = CustomerLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.CustomerLifecycleService"));
        }

        @Override
        public void deliver(Row row) {
            stub.expireCustomer(ExpireCustomerRequest.newBuilder()
                    .setCustomerId(row.liquidityForecastId())
                    .setReason(row.number())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = LiquidityForecastCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.LiquidityForecastCalculationService"));
        var response = reader.compareLiquidityForecastOptions(CompareLiquidityForecastOptionsRequest.newBuilder().setReason("default-backfill-liquidity-forecast-options-id").build());
        Row row = new Row(
                Text.normalize(response.getLiquidityForecast().getLiquidityForecastId()),
                response.getLiquidityForecast().getNumber(),
                response.getBreakdown().getCurrencyCode());
        Map<String, Supplier<Sink>> factories = Map.of(
                "pay-stub-query", () -> new PayStubQuerySink(channels),
                "customer-lifecycle", () -> new CustomerLifecycleSink(channels));
        factories.get("pay-stub-query").get().deliver(row);
    }
}
