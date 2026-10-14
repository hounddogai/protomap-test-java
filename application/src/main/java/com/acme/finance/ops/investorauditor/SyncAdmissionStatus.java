package com.acme.finance.ops.investorauditor;

import com.acme.admissions.v1.AdmissionServiceGrpc;
import com.acme.admissions.v1.CreateAdmissionRequest;
import com.acme.broadcasts.v1.BroadcastQueryServiceGrpc;
import com.acme.broadcasts.v1.BrowseBroadcastsRequest;
import com.acme.customers.v1.ConsentRecord;
import com.acme.customers.v1.ConsentRecordSyncServiceGrpc;
import com.acme.customers.v1.ReconcileConsentRecordsRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.lending.v1.InspectLoanWorkflowRequest;
import com.acme.lending.v1.LoanWorkflowServiceGrpc;

/** Reads acme.admissions.v1.AdmissionService/CreateAdmission and hands what it keeps to the sink of its kind. */
final class SyncAdmissionStatus {
    private SyncAdmissionStatus() {}

    /** What the job keeps of each CreateAdmission response. */
    record Fields(String status, String correlationId, String admissionId) {}

    /** Hands each row on, after noting it. */
    abstract static class Sink {
        final void write(Fields row) {
            System.out.println("handing off " + row.status());
            perform(row);
        }

        protected abstract void perform(Fields row);
    }

    /** Passes rows to acme.lending.v1.LoanWorkflowService. */
    static final class LoanWorkflowSink extends Sink {
        private final LoanWorkflowServiceGrpc.LoanWorkflowServiceBlockingStub stub;

        LoanWorkflowSink(ChannelRegistry channels) {
            this.stub = LoanWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.lending.v1.LoanWorkflowService"));
        }

        @Override
        protected void perform(Fields row) {
            stub.inspectLoanWorkflow(InspectLoanWorkflowRequest.newBuilder().setLoanId(row.correlationId()).build());
        }
    }

    /** Passes rows to acme.broadcasts.v1.BroadcastQueryService. */
    static final class BroadcastQuerySink extends Sink {
        private final BroadcastQueryServiceGrpc.BroadcastQueryServiceBlockingStub stub;

        BroadcastQuerySink(ChannelRegistry channels) {
            this.stub = BroadcastQueryServiceGrpc.newBlockingStub(channels.lookup("acme.broadcasts.v1.BroadcastQueryService"));
        }

        @Override
        protected void perform(Fields row) {
            stub.browseBroadcasts(BrowseBroadcastsRequest.newBuilder()
                    .setFilter(BrowseBroadcastsRequest.Filter.newBuilder().setOwnerId(row.admissionId()))
                    .setOrderBy(row.status())
                    .build());
        }
    }

    /** Passes rows to acme.customers.v1.ConsentRecordSyncService. */
    static final class ConsentRecordSyncSink extends Sink {
        private final ConsentRecordSyncServiceGrpc.ConsentRecordSyncServiceBlockingStub stub;

        ConsentRecordSyncSink(ChannelRegistry channels) {
            this.stub = ConsentRecordSyncServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.ConsentRecordSyncService"));
        }

        @Override
        protected void perform(Fields row) {
            stub.reconcileConsentRecords(ReconcileConsentRecordsRequest.newBuilder()
                    .setConsentRecord(ConsentRecord.newBuilder().setKind(row.admissionId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = AdmissionServiceGrpc.newBlockingStub(channels.lookup("acme.admissions.v1.AdmissionService"));
        var found = source.createAdmission(CreateAdmissionRequest.newBuilder().setRequestId("current-sync-admission-status").build());
        Fields row = new Fields(
                found.getResult().getStatus(),
                found.getAdmission().getCorrelationId(),
                Text.normalize(found.getAdmission().getAdmissionId()));
        Sink sink = new ConsentRecordSyncSink(channels);
        sink.write(row);
    }
}
