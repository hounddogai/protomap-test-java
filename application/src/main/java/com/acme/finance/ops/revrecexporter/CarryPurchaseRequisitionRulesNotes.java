package com.acme.finance.ops.revrecexporter;

import com.acme.audit.v1.ArchiveRetentionPolicyRequest;
import com.acme.audit.v1.RetentionPolicyAdminServiceGrpc;
import com.acme.customers.v1.ConsentRecordWorkflowServiceGrpc;
import com.acme.customers.v1.StartConsentRecordWorkflowRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.procurement.v1.GetPurchaseRequisitionRulesRequest;
import com.acme.procurement.v1.PurchaseRequisitionValidationServiceGrpc;

/** Reads acme.procurement.v1.PurchaseRequisitionValidationService/GetPurchaseRequisitionRules and hands what it keeps to the sink of its kind. */
final class CarryPurchaseRequisitionRulesNotes {
    private CarryPurchaseRequisitionRulesNotes() {}

    /** What the job keeps of each GetPurchaseRequisitionRules response. */
    record Entry(String notes, String status, String number) {}

    /** Hands each row on, after noting it. */
    abstract static class Sink {
        final void apply(Entry row) {
            System.out.println("handing off " + row.notes());
            perform(row);
        }

        protected abstract void perform(Entry row);
    }

    /** Writes rows to acme.audit.v1.RetentionPolicyAdminService. */
    static final class RetentionPolicyAdminSink extends Sink {
        private final RetentionPolicyAdminServiceGrpc.RetentionPolicyAdminServiceBlockingStub stub;

        RetentionPolicyAdminSink(ChannelRegistry channels) {
            this.stub = RetentionPolicyAdminServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.RetentionPolicyAdminService"));
        }

        @Override
        protected void perform(Entry row) {
            stub.archiveRetentionPolicy(ArchiveRetentionPolicyRequest.newBuilder()
                    .setRetentionPolicyId(row.notes())
                    .build());
        }
    }

    /** Sends rows to acme.customers.v1.ConsentRecordWorkflowService. */
    static final class ConsentRecordWorkflowSink extends Sink {
        private final ConsentRecordWorkflowServiceGrpc.ConsentRecordWorkflowServiceBlockingStub stub;

        ConsentRecordWorkflowSink(ChannelRegistry channels) {
            this.stub = ConsentRecordWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.ConsentRecordWorkflowService"));
        }

        @Override
        protected void perform(Entry row) {
            stub.startConsentRecordWorkflow(StartConsentRecordWorkflowRequest.newBuilder()
                    .setReason(row.notes())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = PurchaseRequisitionValidationServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.PurchaseRequisitionValidationService"));
        var reply = upstream.getPurchaseRequisitionRules(GetPurchaseRequisitionRulesRequest.newBuilder().setPurchaseRequisitionId("primary-carry-purchase-requisition-rules-notes").build());
        Entry row = new Entry(
                Text.normalize(reply.getPurchaseRequisition().getNotes()),
                reply.getResult().getStatus(),
                reply.getPurchaseRequisition().getNumber());
        Sink sink = new ConsentRecordWorkflowSink(channels);
        sink.apply(row);
    }
}
