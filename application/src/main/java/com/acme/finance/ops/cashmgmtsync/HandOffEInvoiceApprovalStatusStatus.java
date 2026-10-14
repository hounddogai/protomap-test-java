package com.acme.finance.ops.cashmgmtsync;

import com.acme.common.v1.PageRequest;
import com.acme.compliance.v1.ActivateControlRequest;
import com.acme.compliance.v1.ControlLifecycleServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.invoicing.v1.EInvoiceApprovalServiceGrpc;
import com.acme.invoicing.v1.GetEInvoiceApprovalStatusRequest;
import com.acme.surveys.v1.BrowseSurveysRequest;
import com.acme.surveys.v1.SurveyQueryServiceGrpc;
import com.acme.telematics.v1.SearchTelemetryReadingsRequest;
import com.acme.telematics.v1.TelemetryReadingServiceGrpc;

/** Reads acme.invoicing.v1.EInvoiceApprovalService/GetEInvoiceApprovalStatus and hands what it keeps to the handoff of its kind. */
final class HandOffEInvoiceApprovalStatusStatus {
    private HandOffEInvoiceApprovalStatusStatus() {}

    /** What the job keeps of each GetEInvoiceApprovalStatus response. */
    record Row(String status, String eInvoiceId, String message, String correlationId) {}

    /** Hands each entry on, after noting it. */
    abstract static class Handoff {
        final void apply(Row entry) {
            System.out.println("handing off " + entry.status());
            perform(entry);
        }

        protected abstract void perform(Row entry);
    }

    /** Passes entries to acme.telematics.v1.TelemetryReadingService. */
    static final class TelemetryReadingHandoff extends Handoff {
        private final TelemetryReadingServiceGrpc.TelemetryReadingServiceBlockingStub stub;

        TelemetryReadingHandoff(ChannelRegistry channels) {
            this.stub = TelemetryReadingServiceGrpc.newBlockingStub(channels.lookup("acme.telematics.v1.TelemetryReadingService"));
        }

        @Override
        protected void perform(Row entry) {
            stub.searchTelemetryReadings(SearchTelemetryReadingsRequest.newBuilder()
                    .setOrderBy(entry.message())
                    .setPage(PageRequest.newBuilder().setPageToken(entry.status()))
                    .build());
        }
    }

    /** Hands entries to acme.compliance.v1.ControlLifecycleService. */
    static final class ControlLifecycleHandoff extends Handoff {
        private final ControlLifecycleServiceGrpc.ControlLifecycleServiceBlockingStub stub;

        ControlLifecycleHandoff(ChannelRegistry channels) {
            this.stub = ControlLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.ControlLifecycleService"));
        }

        @Override
        protected void perform(Row entry) {
            stub.activateControl(ActivateControlRequest.newBuilder()
                    .setReason(entry.correlationId())
                    .setControlId(entry.message())
                    .setDetails(ActivateControlRequest.Details.newBuilder().setReasonCode(entry.status()))
                    .build());
        }
    }

    /** Sends entries to acme.surveys.v1.SurveyQueryService. */
    static final class SurveyQueryHandoff extends Handoff {
        private final SurveyQueryServiceGrpc.SurveyQueryServiceBlockingStub stub;

        SurveyQueryHandoff(ChannelRegistry channels) {
            this.stub = SurveyQueryServiceGrpc.newBlockingStub(channels.lookup("acme.surveys.v1.SurveyQueryService"));
        }

        @Override
        protected void perform(Row entry) {
            stub.browseSurveys(BrowseSurveysRequest.newBuilder()
                    .setFilter(BrowseSurveysRequest.Filter.newBuilder().setRegion(entry.eInvoiceId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = EInvoiceApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.EInvoiceApprovalService"));
        var found = upstream.getEInvoiceApprovalStatus(GetEInvoiceApprovalStatusRequest.newBuilder().setEInvoiceId("live-hand-off-e-invoice-approval-status-status").build());
        Row entry = new Row(
                found.getResult().getStatus(),
                found.getEInvoice().getEInvoiceId(),
                found.getResult().getMessage(),
                found.getResult().getCorrelationId());
        Handoff handoff = new TelemetryReadingHandoff(channels);
        handoff.apply(entry);
    }
}
