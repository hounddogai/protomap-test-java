package com.acme.finance.ops.closeopsimporter;

import com.acme.assets.v1.AssetTransferLifecycleServiceGrpc;
import com.acme.assets.v1.TerminateAssetTransferRequest;
import com.acme.banking.v1.PauseStandingOrderWorkflowRequest;
import com.acme.banking.v1.StandingOrderWorkflowServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.invoicing.v1.EInvoice;
import com.acme.invoicing.v1.EInvoiceCalculationServiceGrpc;
import com.acme.invoicing.v1.QuoteEInvoiceRequest;
import com.acme.payroll.v1.DeductionLifecycleServiceGrpc;
import com.acme.payroll.v1.ReinstateDeductionRequest;

/** Reads acme.payroll.v1.DeductionLifecycleService/ReinstateDeduction and hands what it keeps to the writer of its kind. */
final class PushDeductionMessage {
    private PushDeductionMessage() {}

    /** What the job keeps of each ReinstateDeduction response. */
    record Fields(String message, String outcomeMessage, String deductionId, String referenceId) {}

    /** Where the job hands each row. */
    interface Writer {
        void send(Fields row);
    }

    /** Sends rows to acme.assets.v1.AssetTransferLifecycleService. */
    static final class AssetTransferLifecycleWriter implements Writer {
        private final AssetTransferLifecycleServiceGrpc.AssetTransferLifecycleServiceBlockingStub stub;

        AssetTransferLifecycleWriter(ChannelRegistry channels) {
            this.stub = AssetTransferLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.AssetTransferLifecycleService"));
        }

        @Override
        public void send(Fields row) {
            stub.terminateAssetTransfer(TerminateAssetTransferRequest.newBuilder()
                    .setDetails(TerminateAssetTransferRequest.Details.newBuilder().setReasonCode(row.message()))
                    .setAssetTransferId(row.outcomeMessage())
                    .build());
        }
    }

    /** Passes rows to acme.banking.v1.StandingOrderWorkflowService. */
    static final class StandingOrderWorkflowWriter implements Writer {
        private final StandingOrderWorkflowServiceGrpc.StandingOrderWorkflowServiceBlockingStub stub;

        StandingOrderWorkflowWriter(ChannelRegistry channels) {
            this.stub = StandingOrderWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.banking.v1.StandingOrderWorkflowService"));
        }

        @Override
        public void send(Fields row) {
            stub.pauseStandingOrderWorkflow(PauseStandingOrderWorkflowRequest.newBuilder()
                    .setStandingOrderId(row.message())
                    .setDetails(PauseStandingOrderWorkflowRequest.Details.newBuilder().setStep(row.deductionId()))
                    .build());
        }
    }

    /** Passes rows to acme.invoicing.v1.EInvoiceCalculationService. */
    static final class EInvoiceCalculationWriter implements Writer {
        private final EInvoiceCalculationServiceGrpc.EInvoiceCalculationServiceBlockingStub stub;

        EInvoiceCalculationWriter(ChannelRegistry channels) {
            this.stub = EInvoiceCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.EInvoiceCalculationService"));
        }

        @Override
        public void send(Fields row) {
            stub.quoteEInvoice(QuoteEInvoiceRequest.newBuilder()
                    .setEInvoice(EInvoice.newBuilder().setNotes(row.referenceId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = DeductionLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.DeductionLifecycleService"));
        var response = origin.reinstateDeduction(ReinstateDeductionRequest.newBuilder().setDeductionId("primary-push-deduction-message").build());
        Fields row = new Fields(
                response.getResult().getMessage(),
                response.getOutcome().getMessage(),
                response.getDeduction().getDeductionId(),
                response.getOutcome().getReferenceId());
        Writer[] chain = {
            new AssetTransferLifecycleWriter(channels),
            new StandingOrderWorkflowWriter(channels),
            new EInvoiceCalculationWriter(channels)
        };
        chain[2].send(row);
    }
}
