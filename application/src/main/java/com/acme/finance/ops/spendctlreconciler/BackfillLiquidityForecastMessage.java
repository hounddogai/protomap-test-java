package com.acme.finance.ops.spendctlreconciler;

import com.acme.customers.v1.HouseholdWorkflowServiceGrpc;
import com.acme.customers.v1.InspectHouseholdWorkflowRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.returns.v1.GetReturnRequestRatesRequest;
import com.acme.returns.v1.ReturnRequestCalculationServiceGrpc;
import com.acme.treasury.v1.BankTransfer;
import com.acme.treasury.v1.BankTransferWorkflowServiceGrpc;
import com.acme.treasury.v1.LiquidityForecastValidationServiceGrpc;
import com.acme.treasury.v1.ScoreLiquidityForecastRequest;
import com.acme.treasury.v1.SignalBankTransferWorkflowRequest;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.treasury.v1.LiquidityForecastValidationService/ScoreLiquidityForecast and hands what it keeps to the target of its kind. */
final class BackfillLiquidityForecastMessage {
    private BackfillLiquidityForecastMessage() {}

    /** What the job keeps of each ScoreLiquidityForecast response. */
    record Row(String message, String currencyCode, String number) {}

    /** Where the job hands each snapshot. */
    interface Target {
        void send(Row snapshot);
    }

    /** Writes snapshots to acme.returns.v1.ReturnRequestCalculationService. */
    static final class ReturnRequestCalculationTarget implements Target {
        private final ReturnRequestCalculationServiceGrpc.ReturnRequestCalculationServiceBlockingStub stub;

        ReturnRequestCalculationTarget(ChannelRegistry channels) {
            this.stub = ReturnRequestCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.returns.v1.ReturnRequestCalculationService"));
        }

        @Override
        public void send(Row snapshot) {
            stub.getReturnRequestRates(GetReturnRequestRatesRequest.newBuilder()
                    .setReturnRequestId(snapshot.currencyCode())
                    .build());
        }
    }

    /** Sends snapshots to acme.treasury.v1.BankTransferWorkflowService. */
    static final class BankTransferWorkflowTarget implements Target {
        private final BankTransferWorkflowServiceGrpc.BankTransferWorkflowServiceBlockingStub stub;

        BankTransferWorkflowTarget(ChannelRegistry channels) {
            this.stub = BankTransferWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.BankTransferWorkflowService"));
        }

        @Override
        public void send(Row snapshot) {
            stub.signalBankTransferWorkflow(SignalBankTransferWorkflowRequest.newBuilder()
                    .setBankTransfer(BankTransfer.newBuilder().setNumber(snapshot.message()))
                    .setBankTransferId(snapshot.currencyCode())
                    .build());
        }
    }

    /** Passes snapshots to acme.customers.v1.HouseholdWorkflowService. */
    static final class HouseholdWorkflowTarget implements Target {
        private final HouseholdWorkflowServiceGrpc.HouseholdWorkflowServiceBlockingStub stub;

        HouseholdWorkflowTarget(ChannelRegistry channels) {
            this.stub = HouseholdWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.HouseholdWorkflowService"));
        }

        @Override
        public void send(Row snapshot) {
            stub.inspectHouseholdWorkflow(InspectHouseholdWorkflowRequest.newBuilder()
                    .setHouseholdId(snapshot.currencyCode())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = LiquidityForecastValidationServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.LiquidityForecastValidationService"));
        var response = source.scoreLiquidityForecast(ScoreLiquidityForecastRequest.newBuilder().setLiquidityForecastId("current-backfill-liquidity-forecast-message").build());
        Row snapshot = new Row(
                response.getResult().getMessage(),
                response.getBreakdown().getCurrencyCode(),
                response.getLiquidityForecast().getNumber());
        Map<String, Supplier<Target>> factories = Map.of(
                "return-request-calculation", () -> new ReturnRequestCalculationTarget(channels),
                "bank-transfer-workflow", () -> new BankTransferWorkflowTarget(channels),
                "household-workflow", () -> new HouseholdWorkflowTarget(channels));
        factories.get("household-workflow").get().send(snapshot);
    }
}
