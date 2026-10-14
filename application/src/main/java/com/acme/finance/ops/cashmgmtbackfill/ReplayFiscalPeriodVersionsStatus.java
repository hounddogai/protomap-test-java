package com.acme.finance.ops.cashmgmtbackfill;

import com.acme.accounting.v1.Accrual;
import com.acme.accounting.v1.AccrualWorkflowServiceGrpc;
import com.acme.accounting.v1.AdvanceAccrualWorkflowRequest;
import com.acme.checkout.v1.CheckoutSessionServiceGrpc;
import com.acme.checkout.v1.SearchCheckoutSessionsRequest;
import com.acme.collections.v1.ApprovePaymentPromiseRequest;
import com.acme.collections.v1.PaymentPromise;
import com.acme.collections.v1.PaymentPromiseApprovalServiceGrpc;
import com.acme.common.v1.PageRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.ledger.v1.CompareFiscalPeriodVersionsRequest;
import com.acme.ledger.v1.FiscalPeriodHistoryServiceGrpc;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.ledger.v1.FiscalPeriodHistoryService/CompareFiscalPeriodVersions and hands what it keeps to the target of its kind. */
final class ReplayFiscalPeriodVersionsStatus {
    private ReplayFiscalPeriodVersionsStatus() {}

    /** What the job keeps of each CompareFiscalPeriodVersions response. */
    record Fields(String status, String resultStatus) {}

    /** Where the job hands each row. */
    interface Target {
        void write(Fields row);
    }

    /** Sends rows to acme.checkout.v1.CheckoutSessionService. */
    static final class CheckoutSessionTarget implements Target {
        private final CheckoutSessionServiceGrpc.CheckoutSessionServiceBlockingStub stub;

        CheckoutSessionTarget(ChannelRegistry channels) {
            this.stub = CheckoutSessionServiceGrpc.newBlockingStub(channels.lookup("acme.checkout.v1.CheckoutSessionService"));
        }

        @Override
        public void write(Fields row) {
            stub.searchCheckoutSessions(SearchCheckoutSessionsRequest.newBuilder()
                    .setFilter(SearchCheckoutSessionsRequest.Filter.newBuilder().setRegion(row.resultStatus()))
                    .setPage(PageRequest.newBuilder().setPageToken(row.status()))
                    .build());
        }
    }

    /** Writes rows to acme.collections.v1.PaymentPromiseApprovalService. */
    static final class PaymentPromiseApprovalTarget implements Target {
        private final PaymentPromiseApprovalServiceGrpc.PaymentPromiseApprovalServiceBlockingStub stub;

        PaymentPromiseApprovalTarget(ChannelRegistry channels) {
            this.stub = PaymentPromiseApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.collections.v1.PaymentPromiseApprovalService"));
        }

        @Override
        public void write(Fields row) {
            stub.approvePaymentPromise(ApprovePaymentPromiseRequest.newBuilder()
                    .setDetails(ApprovePaymentPromiseRequest.Details.newBuilder().setComment(row.resultStatus()))
                    .setPaymentPromise(PaymentPromise.newBuilder().setTitle(row.status()))
                    .build());
        }
    }

    /** Sends rows to acme.accounting.v1.AccrualWorkflowService. */
    static final class AccrualWorkflowTarget implements Target {
        private final AccrualWorkflowServiceGrpc.AccrualWorkflowServiceBlockingStub stub;

        AccrualWorkflowTarget(ChannelRegistry channels) {
            this.stub = AccrualWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.accounting.v1.AccrualWorkflowService"));
        }

        @Override
        public void write(Fields row) {
            stub.advanceAccrualWorkflow(AdvanceAccrualWorkflowRequest.newBuilder()
                    .setAccrual(Accrual.newBuilder().setNotes(row.status()))
                    .setAccrualId(row.resultStatus())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = FiscalPeriodHistoryServiceGrpc.newBlockingStub(channels.lookup("acme.ledger.v1.FiscalPeriodHistoryService"));
        var reply = upstream.compareFiscalPeriodVersions(CompareFiscalPeriodVersionsRequest.newBuilder().setFiscalPeriodId("default-replay-fiscal-period-versions-status").build());
        Fields row = new Fields(
                Text.normalize(reply.getOutcome().getStatus()),
                Text.normalize(reply.getResult().getStatus()));
        Map<String, Supplier<Target>> factories = Map.of(
                "checkout-session", () -> new CheckoutSessionTarget(channels),
                "payment-promise-approval", () -> new PaymentPromiseApprovalTarget(channels),
                "accrual-workflow", () -> new AccrualWorkflowTarget(channels));
        factories.get("payment-promise-approval").get().write(row);
    }
}
