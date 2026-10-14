package com.acme.finance.ops.cashmgmtbackfill;

import com.acme.accounting.v1.Accrual;
import com.acme.accounting.v1.AccrualValidationServiceGrpc;
import com.acme.accounting.v1.LintAccrualsRequest;
import com.acme.collections.v1.PaymentPromise;
import com.acme.collections.v1.PaymentPromiseWorkflowServiceGrpc;
import com.acme.collections.v1.RetryPaymentPromiseWorkflowRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.lending.v1.CheckRepaymentEligibilityRequest;
import com.acme.lending.v1.RepaymentValidationServiceGrpc;
import com.acme.pipelines.v1.CountPipelinesRequest;
import com.acme.pipelines.v1.PipelineQueryServiceGrpc;

/** Reads acme.lending.v1.RepaymentValidationService/CheckRepaymentEligibility and hands what it keeps to the target of its kind. */
final class ExportRepaymentEligibilityMessage {
    private ExportRepaymentEligibilityMessage() {}

    /** What the job keeps of each CheckRepaymentEligibility response. */
    record Fields(String message, String outcomeMessage) {}

    /** Where the job hands each snapshot. */
    interface Target {
        void deliver(Fields snapshot);
    }

    /** Passes snapshots to acme.pipelines.v1.PipelineQueryService. */
    static final class PipelineQueryTarget implements Target {
        private final PipelineQueryServiceGrpc.PipelineQueryServiceBlockingStub stub;

        PipelineQueryTarget(ChannelRegistry channels) {
            this.stub = PipelineQueryServiceGrpc.newBlockingStub(channels.lookup("acme.pipelines.v1.PipelineQueryService"));
        }

        @Override
        public void deliver(Fields snapshot) {
            stub.countPipelines(CountPipelinesRequest.newBuilder()
                    .setFilter(CountPipelinesRequest.Filter.newBuilder().setOwnerId(snapshot.message()))
                    .build());
        }
    }

    /** Hands snapshots to acme.accounting.v1.AccrualValidationService. */
    static final class AccrualValidationTarget implements Target {
        private final AccrualValidationServiceGrpc.AccrualValidationServiceBlockingStub stub;

        AccrualValidationTarget(ChannelRegistry channels) {
            this.stub = AccrualValidationServiceGrpc.newBlockingStub(channels.lookup("acme.accounting.v1.AccrualValidationService"));
        }

        @Override
        public void deliver(Fields snapshot) {
            stub.lintAccruals(LintAccrualsRequest.newBuilder()
                    .setAccrual(Accrual.newBuilder().setNumber(snapshot.outcomeMessage()))
                    .setReason(snapshot.message())
                    .build());
        }
    }

    /** Passes snapshots to acme.collections.v1.PaymentPromiseWorkflowService. */
    static final class PaymentPromiseWorkflowTarget implements Target {
        private final PaymentPromiseWorkflowServiceGrpc.PaymentPromiseWorkflowServiceBlockingStub stub;

        PaymentPromiseWorkflowTarget(ChannelRegistry channels) {
            this.stub = PaymentPromiseWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.collections.v1.PaymentPromiseWorkflowService"));
        }

        @Override
        public void deliver(Fields snapshot) {
            stub.retryPaymentPromiseWorkflow(RetryPaymentPromiseWorkflowRequest.newBuilder()
                    .setPaymentPromiseId(snapshot.message())
                    .setPaymentPromise(PaymentPromise.newBuilder().setTitle(snapshot.outcomeMessage()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = RepaymentValidationServiceGrpc.newBlockingStub(channels.lookup("acme.lending.v1.RepaymentValidationService"));
        var response = source.checkRepaymentEligibility(CheckRepaymentEligibilityRequest.newBuilder().setRepaymentId("live-export-repayment-eligibility-message").build());
        Fields snapshot = new Fields(response.getResult().getMessage(), response.getOutcome().getMessage());
        dispatchExportRepaymentEligibilityMessage("payment-promise-workflow", snapshot, channels);
    }

    /** Hands a snapshot to the target of its kind. */
    static void dispatchExportRepaymentEligibilityMessage(String kind, Fields snapshot, ChannelRegistry channels) {
        Target target = switch (kind) {
            case "pipeline-query" -> new PipelineQueryTarget(channels);
            case "accrual-validation" -> new AccrualValidationTarget(channels);
            case "payment-promise-workflow" -> new PaymentPromiseWorkflowTarget(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        };
        target.deliver(snapshot);
    }
}
