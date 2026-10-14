package com.acme.finance.ops.revrecexporter;

import com.acme.billing.v1.CommentInvoiceApprovalRequest;
import com.acme.billing.v1.Invoice;
import com.acme.billing.v1.InvoiceApprovalServiceGrpc;
import com.acme.collections.v1.ApproveCollectionCaseRequest;
import com.acme.collections.v1.CollectionCaseApprovalServiceGrpc;
import com.acme.contracts.v1.Contract;
import com.acme.contracts.v1.ContractWorkflowServiceGrpc;
import com.acme.contracts.v1.SignalContractWorkflowRequest;
import com.acme.customers.v1.PreferenceReportingServiceGrpc;
import com.acme.customers.v1.SharePreferenceReportRequest;
import com.acme.finance.platform.ChannelRegistry;

/** Reads acme.collections.v1.CollectionCaseApprovalService/ApproveCollectionCase and hands what it keeps to the sink of its kind. */
final class CopyCollectionCaseSubject {
    private CopyCollectionCaseSubject() {}

    /** What the job keeps of each ApproveCollectionCase response. */
    record Entry(String subject, String status, String message) {}

    /** Hands each row on, after noting it. */
    abstract static class Sink {
        final void forward(Entry row) {
            System.out.println("handing off " + row.subject());
            perform(row);
        }

        protected abstract void perform(Entry row);
    }

    /** Passes rows to acme.contracts.v1.ContractWorkflowService. */
    static final class ContractWorkflowSink extends Sink {
        private final ContractWorkflowServiceGrpc.ContractWorkflowServiceBlockingStub stub;

        ContractWorkflowSink(ChannelRegistry channels) {
            this.stub = ContractWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.contracts.v1.ContractWorkflowService"));
        }

        @Override
        protected void perform(Entry row) {
            stub.signalContractWorkflow(SignalContractWorkflowRequest.newBuilder()
                    .setContract(Contract.newBuilder().setContractId(row.message()))
                    .setDetails(SignalContractWorkflowRequest.Details.newBuilder().setStep(row.subject()))
                    .setReason(row.status())
                    .build());
        }
    }

    /** Sends rows to acme.billing.v1.InvoiceApprovalService. */
    static final class InvoiceApprovalSink extends Sink {
        private final InvoiceApprovalServiceGrpc.InvoiceApprovalServiceBlockingStub stub;

        InvoiceApprovalSink(ChannelRegistry channels) {
            this.stub = InvoiceApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.InvoiceApprovalService"));
        }

        @Override
        protected void perform(Entry row) {
            stub.commentInvoiceApproval(CommentInvoiceApprovalRequest.newBuilder()
                    .setInvoice(Invoice.newBuilder().setInvoiceId(row.subject()))
                    .setDetails(CommentInvoiceApprovalRequest.Details.newBuilder().setApproverEmail(row.status()))
                    .setInvoiceId(row.message())
                    .build());
        }
    }

    /** Sends rows to acme.customers.v1.PreferenceReportingService. */
    static final class PreferenceReportingSink extends Sink {
        private final PreferenceReportingServiceGrpc.PreferenceReportingServiceBlockingStub stub;

        PreferenceReportingSink(ChannelRegistry channels) {
            this.stub = PreferenceReportingServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.PreferenceReportingService"));
        }

        @Override
        protected void perform(Entry row) {
            stub.sharePreferenceReport(SharePreferenceReportRequest.newBuilder()
                    .setReason(row.status())
                    .setDetails(SharePreferenceReportRequest.Details.newBuilder().setChannel(row.message()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = CollectionCaseApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.collections.v1.CollectionCaseApprovalService"));
        var got = upstream.approveCollectionCase(ApproveCollectionCaseRequest.newBuilder().setCollectionCaseId("main-copy-collection-case-subject").build());
        Entry row = new Entry(
                got.getCollectionCase().getSubject(),
                got.getOutcome().getStatus(),
                got.getOutcome().getMessage());
        Sink sink = new ContractWorkflowSink(channels);
        sink.forward(row);
    }
}
