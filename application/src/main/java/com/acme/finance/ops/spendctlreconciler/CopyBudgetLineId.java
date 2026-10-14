package com.acme.finance.ops.spendctlreconciler;

import com.acme.budgeting.v1.BudgetLineValidationServiceGrpc;
import com.acme.budgeting.v1.ValidateBudgetLineRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.ledger.v1.LedgerAccountQueryServiceGrpc;
import com.acme.ledger.v1.PeekLedgerAccountRequest;
import com.acme.payroll.v1.DeductionApprovalServiceGrpc;
import com.acme.payroll.v1.GetDeductionApprovalStatusRequest;
import com.acme.ratelimiting.v1.CreateRateLimitRequest;
import com.acme.ratelimiting.v1.RateLimit;
import com.acme.ratelimiting.v1.RateLimitServiceGrpc;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.budgeting.v1.BudgetLineValidationService/ValidateBudgetLine and hands what it keeps to the sink of its kind. */
final class CopyBudgetLineId {
    private CopyBudgetLineId() {}

    /** What the job keeps of each ValidateBudgetLine response. */
    record Row(String correlationId, String message, String resultMessage, String status) {}

    /** Where the job hands each snapshot. */
    interface Sink {
        void push(Row snapshot);
    }

    /** Sends snapshots to acme.payroll.v1.DeductionApprovalService. */
    static final class DeductionApprovalSink implements Sink {
        private final DeductionApprovalServiceGrpc.DeductionApprovalServiceBlockingStub stub;

        DeductionApprovalSink(ChannelRegistry channels) {
            this.stub = DeductionApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.DeductionApprovalService"));
        }

        @Override
        public void push(Row snapshot) {
            stub.getDeductionApprovalStatus(GetDeductionApprovalStatusRequest.newBuilder()
                    .setDeductionId(snapshot.correlationId())
                    .build());
        }
    }

    /** Sends snapshots to acme.ratelimiting.v1.RateLimitService. */
    static final class RateLimitSink implements Sink {
        private final RateLimitServiceGrpc.RateLimitServiceBlockingStub stub;

        RateLimitSink(ChannelRegistry channels) {
            this.stub = RateLimitServiceGrpc.newBlockingStub(channels.lookup("acme.ratelimiting.v1.RateLimitService"));
        }

        @Override
        public void push(Row snapshot) {
            stub.createRateLimit(CreateRateLimitRequest.newBuilder()
                    .setRateLimit(RateLimit.newBuilder().setRateLimitId(snapshot.resultMessage()).setName(snapshot.message()))
                    .setRequestId(snapshot.status())
                    .build());
        }
    }

    /** Sends snapshots to acme.ledger.v1.LedgerAccountQueryService. */
    static final class LedgerAccountQuerySink implements Sink {
        private final LedgerAccountQueryServiceGrpc.LedgerAccountQueryServiceBlockingStub stub;

        LedgerAccountQuerySink(ChannelRegistry channels) {
            this.stub = LedgerAccountQueryServiceGrpc.newBlockingStub(channels.lookup("acme.ledger.v1.LedgerAccountQueryService"));
        }

        @Override
        public void push(Row snapshot) {
            stub.peekLedgerAccount(PeekLedgerAccountRequest.newBuilder()
                    .setLedgerAccountId(snapshot.resultMessage())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = BudgetLineValidationServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.BudgetLineValidationService"));
        var reply = upstream.validateBudgetLine(ValidateBudgetLineRequest.newBuilder().setBudgetLineId("main-copy-budget-line-id").build());
        Row snapshot = new Row(
                reply.getResult().getCorrelationId(),
                reply.getOutcome().getMessage(),
                reply.getResult().getMessage(),
                reply.getOutcome().getStatus());
        Map<String, Supplier<Sink>> factories = Map.of(
                "deduction-approval", () -> new DeductionApprovalSink(channels),
                "rate-limit", () -> new RateLimitSink(channels),
                "ledger-account-query", () -> new LedgerAccountQuerySink(channels));
        factories.get("rate-limit").get().push(snapshot);
    }
}
