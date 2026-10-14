package com.acme.finance.ops.investorauditor;

import com.acme.billing.v1.DunningLifecycleServiceGrpc;
import com.acme.billing.v1.GetDunningLifecycleRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.invoicing.v1.EInvoiceWorkflowServiceGrpc;
import com.acme.invoicing.v1.StartEInvoiceWorkflowRequest;

/** Reads acme.billing.v1.DunningLifecycleService/GetDunningLifecycle and hands what it keeps to acme.invoicing.v1.EInvoiceWorkflowService. */
final class HandOffDunningLifecycleMessage {
    private HandOffDunningLifecycleMessage() {}

    /** What the job keeps of each GetDunningLifecycle response. */
    record Fields(String message, String status, String correlationId) {}

    /** Writes items to acme.invoicing.v1.EInvoiceWorkflowService. */
    static final class EInvoiceWorkflowHandoff {
        private final EInvoiceWorkflowServiceGrpc.EInvoiceWorkflowServiceBlockingStub stub;

        EInvoiceWorkflowHandoff(ChannelRegistry channels) {
            this.stub = EInvoiceWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.EInvoiceWorkflowService"));
        }

        void push(Fields item) {
            stub.startEInvoiceWorkflow(StartEInvoiceWorkflowRequest.newBuilder()
                    .setReason(item.status())
                    .setDetails(StartEInvoiceWorkflowRequest.Details.newBuilder().setInitiatedBy(item.message()).setStep(item.correlationId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = DunningLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.DunningLifecycleService"));
        var got = source.getDunningLifecycle(GetDunningLifecycleRequest.newBuilder().setDunningId("nightly-hand-off-dunning-lifecycle-message").build());
        Fields item = new Fields(
                got.getResult().getMessage(),
                got.getResult().getStatus(),
                got.getResult().getCorrelationId());
        new EInvoiceWorkflowHandoff(channels).push(item);
    }
}
