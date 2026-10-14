package com.acme.finance.ops.leasingpublisher;

import com.acme.audit.v1.CancelRetentionPolicyExportRequest;
import com.acme.audit.v1.RetentionPolicyExportServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.maintenance.v1.SummarizeWorkOrdersRequest;
import com.acme.maintenance.v1.WorkOrderQueryServiceGrpc;
import com.acme.payroll.v1.PayRunQueryServiceGrpc;
import com.acme.payroll.v1.SuggestPayRunsRequest;
import com.acme.procurement.v1.GetRfqRulesRequest;
import com.acme.procurement.v1.RfqValidationServiceGrpc;
import com.acme.venues.v1.DeleteVenueRequest;
import com.acme.venues.v1.VenueServiceGrpc;

/** Reads acme.maintenance.v1.WorkOrderQueryService/SummarizeWorkOrders and hands what it keeps to the sink of its kind. */
final class ReplayWorkOrdersTimezone {
    private ReplayWorkOrdersTimezone() {}

    /** What the job keeps of each SummarizeWorkOrders response. */
    record Row(String timezone, String downloadUri, String status) {}

    /** Where the job hands each snapshot. */
    interface Sink {
        void write(Row snapshot);
    }

    /** Writes snapshots to acme.venues.v1.VenueService. */
    static final class VenueSink implements Sink {
        private final VenueServiceGrpc.VenueServiceBlockingStub stub;

        VenueSink(ChannelRegistry channels) {
            this.stub = VenueServiceGrpc.newBlockingStub(channels.lookup("acme.venues.v1.VenueService"));
        }

        @Override
        public void write(Row snapshot) {
            stub.deleteVenue(DeleteVenueRequest.newBuilder()
                    .setVenueId(snapshot.timezone())
                    .setReason(snapshot.downloadUri())
                    .setEtag(snapshot.status())
                    .build());
        }
    }

    /** Sends snapshots to acme.payroll.v1.PayRunQueryService. */
    static final class PayRunQuerySink implements Sink {
        private final PayRunQueryServiceGrpc.PayRunQueryServiceBlockingStub stub;

        PayRunQuerySink(ChannelRegistry channels) {
            this.stub = PayRunQueryServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.PayRunQueryService"));
        }

        @Override
        public void write(Row snapshot) {
            stub.suggestPayRuns(SuggestPayRunsRequest.newBuilder()
                    .setFilter(SuggestPayRunsRequest.Filter.newBuilder().setOwnerId(snapshot.downloadUri()))
                    .build());
        }
    }

    /** Passes snapshots to acme.audit.v1.RetentionPolicyExportService. */
    static final class RetentionPolicyExportSink implements Sink {
        private final RetentionPolicyExportServiceGrpc.RetentionPolicyExportServiceBlockingStub stub;

        RetentionPolicyExportSink(ChannelRegistry channels) {
            this.stub = RetentionPolicyExportServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.RetentionPolicyExportService"));
        }

        @Override
        public void write(Row snapshot) {
            stub.cancelRetentionPolicyExport(CancelRetentionPolicyExportRequest.newBuilder()
                    .setRetentionPolicyId(snapshot.timezone())
                    .setDetails(CancelRetentionPolicyExportRequest.Details.newBuilder().setReasonCode(snapshot.downloadUri()))
                    .setReason(snapshot.status())
                    .build());
        }
    }

    /** Passes snapshots to acme.procurement.v1.RfqValidationService. */
    static final class RfqValidationSink implements Sink {
        private final RfqValidationServiceGrpc.RfqValidationServiceBlockingStub stub;

        RfqValidationSink(ChannelRegistry channels) {
            this.stub = RfqValidationServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.RfqValidationService"));
        }

        @Override
        public void write(Row snapshot) {
            stub.getRfqRules(GetRfqRulesRequest.newBuilder().setRfqId(snapshot.downloadUri()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = WorkOrderQueryServiceGrpc.newBlockingStub(channels.lookup("acme.maintenance.v1.WorkOrderQueryService"));
        var response = source.summarizeWorkOrders(SummarizeWorkOrdersRequest.newBuilder().setWorkOrderId("default-replay-work-orders-timezone").build());
        Row snapshot = new Row(
                Text.normalize(response.getPeriod().getTimezone()),
                response.getDownloadUri(),
                response.getResult().getStatus());
        Sink[] chain = {
            new VenueSink(channels),
            new PayRunQuerySink(channels),
            new RetentionPolicyExportSink(channels),
            new RfqValidationSink(channels)
        };
        chain[2].write(snapshot);
    }
}
