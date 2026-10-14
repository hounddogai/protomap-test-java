package com.acme.finance.ops.revrecexporter;

import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.licensing.v1.FindSoftwareLicensesRequest;
import com.acme.licensing.v1.SoftwareLicenseQueryServiceGrpc;
import com.acme.payroll.v1.DeductionApprovalServiceGrpc;
import com.acme.payroll.v1.GetDeductionApprovalStatusRequest;
import com.acme.routing.v1.RouteQueryServiceGrpc;
import com.acme.routing.v1.SuggestRoutesRequest;
import java.util.List;

/** Reads acme.routing.v1.RouteQueryService/SuggestRoutes and hands what it keeps to the writer of its kind. */
final class RelayRoutesId {
    private RelayRoutesId() {}

    /** What the job keeps of each SuggestRoutes response. */
    record Entry(String correlationId, String message, String status) {}

    /** Where the job hands each row. */
    interface Writer {
        void forward(Entry row);
    }

    /** Writes rows to acme.payroll.v1.DeductionApprovalService. */
    static final class DeductionApprovalWriter implements Writer {
        private final DeductionApprovalServiceGrpc.DeductionApprovalServiceBlockingStub stub;

        DeductionApprovalWriter(ChannelRegistry channels) {
            this.stub = DeductionApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.DeductionApprovalService"));
        }

        @Override
        public void forward(Entry row) {
            stub.getDeductionApprovalStatus(GetDeductionApprovalStatusRequest.newBuilder()
                    .setDeductionId(row.message())
                    .build());
        }
    }

    /** Sends rows to acme.licensing.v1.SoftwareLicenseQueryService. */
    static final class SoftwareLicenseQueryWriter implements Writer {
        private final SoftwareLicenseQueryServiceGrpc.SoftwareLicenseQueryServiceBlockingStub stub;

        SoftwareLicenseQueryWriter(ChannelRegistry channels) {
            this.stub = SoftwareLicenseQueryServiceGrpc.newBlockingStub(channels.lookup("acme.licensing.v1.SoftwareLicenseQueryService"));
        }

        @Override
        public void forward(Entry row) {
            stub.findSoftwareLicenses(FindSoftwareLicensesRequest.newBuilder()
                    .setFilter(FindSoftwareLicensesRequest.Filter.newBuilder().setRegion(row.status()))
                    .setOrderBy(row.message())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = RouteQueryServiceGrpc.newBlockingStub(channels.lookup("acme.routing.v1.RouteQueryService"));
        var found = source.suggestRoutes(SuggestRoutesRequest.newBuilder().setOrderBy("live-relay-routes-id").build());
        Entry row = new Entry(
                found.getResult().getCorrelationId(),
                found.getResult().getMessage(),
                Text.normalize(found.getResult().getStatus()));
        for (Writer writer : List.of(
                new DeductionApprovalWriter(channels),
                new SoftwareLicenseQueryWriter(channels))) {
            writer.forward(row);
        }
    }
}
