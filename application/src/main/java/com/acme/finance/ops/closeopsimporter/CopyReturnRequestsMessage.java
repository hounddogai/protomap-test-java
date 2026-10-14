package com.acme.finance.ops.closeopsimporter;

import com.acme.audit.v1.AuditTrail;
import com.acme.audit.v1.AuditTrailValidationServiceGrpc;
import com.acme.audit.v1.CheckAuditTrailEligibilityRequest;
import com.acme.budgeting.v1.ValidateVarianceRequest;
import com.acme.budgeting.v1.VarianceValidationServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.ledger.v1.FiscalPeriodExportServiceGrpc;
import com.acme.ledger.v1.ShareFiscalPeriodExportRequest;
import com.acme.returns.v1.ReturnRequestServiceGrpc;
import com.acme.returns.v1.SearchReturnRequestsRequest;
import java.util.Map;

/** Reads acme.returns.v1.ReturnRequestService/SearchReturnRequests and hands what it keeps to the target of its kind. */
final class CopyReturnRequestsMessage {
    private CopyReturnRequestsMessage() {}

    /** What the job keeps of each SearchReturnRequests response. */
    record Entry(String message, String correlationId) {}

    /** Where the job hands each row. */
    interface Target {
        void deliver(Entry row);
    }

    /** Sends rows to acme.audit.v1.AuditTrailValidationService. */
    static final class AuditTrailValidationTarget implements Target {
        private final AuditTrailValidationServiceGrpc.AuditTrailValidationServiceBlockingStub stub;

        AuditTrailValidationTarget(ChannelRegistry channels) {
            this.stub = AuditTrailValidationServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.AuditTrailValidationService"));
        }

        @Override
        public void deliver(Entry row) {
            stub.checkAuditTrailEligibility(CheckAuditTrailEligibilityRequest.newBuilder()
                    .setAuditTrailId(row.correlationId())
                    .setAuditTrail(AuditTrail.newBuilder().setNotes(row.message()))
                    .build());
        }
    }

    /** Sends rows to acme.ledger.v1.FiscalPeriodExportService. */
    static final class FiscalPeriodExportTarget implements Target {
        private final FiscalPeriodExportServiceGrpc.FiscalPeriodExportServiceBlockingStub stub;

        FiscalPeriodExportTarget(ChannelRegistry channels) {
            this.stub = FiscalPeriodExportServiceGrpc.newBlockingStub(channels.lookup("acme.ledger.v1.FiscalPeriodExportService"));
        }

        @Override
        public void deliver(Entry row) {
            stub.shareFiscalPeriodExport(ShareFiscalPeriodExportRequest.newBuilder()
                    .setDetails(ShareFiscalPeriodExportRequest.Details.newBuilder().setTemplateId(row.correlationId()))
                    .setReason(row.message())
                    .build());
        }
    }

    /** Sends rows to acme.budgeting.v1.VarianceValidationService. */
    static final class VarianceValidationTarget implements Target {
        private final VarianceValidationServiceGrpc.VarianceValidationServiceBlockingStub stub;

        VarianceValidationTarget(ChannelRegistry channels) {
            this.stub = VarianceValidationServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.VarianceValidationService"));
        }

        @Override
        public void deliver(Entry row) {
            stub.validateVariance(ValidateVarianceRequest.newBuilder().setVarianceId(row.correlationId()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = ReturnRequestServiceGrpc.newBlockingStub(channels.lookup("acme.returns.v1.ReturnRequestService"));
        var response = source.searchReturnRequests(SearchReturnRequestsRequest.newBuilder().setOrderBy("nightly-copy-return-requests-message").build());
        Entry row = new Entry(response.getResult().getMessage(), response.getResult().getCorrelationId());
        Map<String, Target> registry = Map.of(
                "audit-trail-validation", new AuditTrailValidationTarget(channels),
                "fiscal-period-export", new FiscalPeriodExportTarget(channels),
                "variance-validation", new VarianceValidationTarget(channels));
        for (String kind : registry.keySet()) {
            if (!kind.equals("fiscal-period-export")) {
                continue;
            }
            registry.get(kind).deliver(row);
        }
    }
}
