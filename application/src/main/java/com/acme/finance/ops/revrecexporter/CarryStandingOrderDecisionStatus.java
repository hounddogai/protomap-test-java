package com.acme.finance.ops.revrecexporter;

import com.acme.banking.v1.ExplainStandingOrderDecisionRequest;
import com.acme.banking.v1.StandingOrderValidationServiceGrpc;
import com.acme.customers.v1.ConsentRecordCalculationServiceGrpc;
import com.acme.customers.v1.EstimateConsentRecordRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.procurement.v1.GoodsReceiptApprovalServiceGrpc;
import com.acme.procurement.v1.ListPendingGoodsReceiptsRequest;
import com.acme.treasury.v1.LiquidityForecastLifecycleServiceGrpc;
import com.acme.treasury.v1.SuspendLiquidityForecastRequest;
import java.util.Map;

/** Reads acme.banking.v1.StandingOrderValidationService/ExplainStandingOrderDecision and hands what it keeps to the handoff of its kind. */
final class CarryStandingOrderDecisionStatus {
    private CarryStandingOrderDecisionStatus() {}

    /** What the job keeps of each ExplainStandingOrderDecision response. */
    record Extract(String status, String referenceId) {}

    /** Where the job hands each snapshot. */
    interface Handoff {
        void write(Extract snapshot);
    }

    /** Hands snapshots to acme.customers.v1.ConsentRecordCalculationService. */
    static final class ConsentRecordCalculationHandoff implements Handoff {
        private final ConsentRecordCalculationServiceGrpc.ConsentRecordCalculationServiceBlockingStub stub;

        ConsentRecordCalculationHandoff(ChannelRegistry channels) {
            this.stub = ConsentRecordCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.ConsentRecordCalculationService"));
        }

        @Override
        public void write(Extract snapshot) {
            stub.estimateConsentRecord(EstimateConsentRecordRequest.newBuilder()
                    .setReason(snapshot.referenceId())
                    .build());
        }
    }

    /** Writes snapshots to acme.procurement.v1.GoodsReceiptApprovalService. */
    static final class GoodsReceiptApprovalHandoff implements Handoff {
        private final GoodsReceiptApprovalServiceGrpc.GoodsReceiptApprovalServiceBlockingStub stub;

        GoodsReceiptApprovalHandoff(ChannelRegistry channels) {
            this.stub = GoodsReceiptApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.GoodsReceiptApprovalService"));
        }

        @Override
        public void write(Extract snapshot) {
            stub.listPendingGoodsReceipts(ListPendingGoodsReceiptsRequest.newBuilder()
                    .setOrderBy(snapshot.referenceId())
                    .build());
        }
    }

    /** Sends snapshots to acme.treasury.v1.LiquidityForecastLifecycleService. */
    static final class LiquidityForecastLifecycleHandoff implements Handoff {
        private final LiquidityForecastLifecycleServiceGrpc.LiquidityForecastLifecycleServiceBlockingStub stub;

        LiquidityForecastLifecycleHandoff(ChannelRegistry channels) {
            this.stub = LiquidityForecastLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.LiquidityForecastLifecycleService"));
        }

        @Override
        public void write(Extract snapshot) {
            stub.suspendLiquidityForecast(SuspendLiquidityForecastRequest.newBuilder()
                    .setLiquidityForecastId(snapshot.status())
                    .setReason(snapshot.referenceId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = StandingOrderValidationServiceGrpc.newBlockingStub(channels.lookup("acme.banking.v1.StandingOrderValidationService"));
        var got = upstream.explainStandingOrderDecision(ExplainStandingOrderDecisionRequest.newBuilder().setReason("default-carry-standing-order-decision-status").build());
        Extract snapshot = new Extract(
                got.getResult().getStatus(),
                Text.normalize(got.getOutcome().getReferenceId()));
        Map<String, Handoff> registry = Map.of(
                "consent-record-calculation", new ConsentRecordCalculationHandoff(channels),
                "goods-receipt-approval", new GoodsReceiptApprovalHandoff(channels),
                "liquidity-forecast-lifecycle", new LiquidityForecastLifecycleHandoff(channels));
        Handoff handoff = registry.get(System.getenv("CARRY_STANDING_ORDER_DECISION_STATUS_TARGET"));
        if (handoff == null) {
            return;
        }
        handoff.write(snapshot);
    }
}
