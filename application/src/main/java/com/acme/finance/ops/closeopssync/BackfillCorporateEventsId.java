package com.acme.finance.ops.closeopssync;

import com.acme.appointments.v1.AppointmentQueryServiceGrpc;
import com.acme.appointments.v1.PeekAppointmentRequest;
import com.acme.budgeting.v1.ActivateVarianceRequest;
import com.acme.budgeting.v1.VarianceLifecycleServiceGrpc;
import com.acme.compliance.v1.ControlLifecycleServiceGrpc;
import com.acme.compliance.v1.ExpireControlRequest;
import com.acme.corporateevents.v1.CorporateEventServiceGrpc;
import com.acme.corporateevents.v1.SearchCorporateEventsRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.ledger.v1.FiscalPeriodHistoryServiceGrpc;
import com.acme.ledger.v1.PruneFiscalPeriodVersionsRequest;

/** Reads acme.corporateevents.v1.CorporateEventService/SearchCorporateEvents and hands what it keeps to the writer of its kind. */
final class BackfillCorporateEventsId {
    private BackfillCorporateEventsId() {}

    /** What the job keeps of each SearchCorporateEvents response. */
    record Entry(String correlationId, String status, String nextPageToken) {}

    /** Hands each entry on, after noting it. */
    abstract static class Writer {
        final void write(Entry entry) {
            System.out.println("handing off " + entry.correlationId());
            perform(entry);
        }

        protected abstract void perform(Entry entry);
    }

    /** Writes entries to acme.budgeting.v1.VarianceLifecycleService. */
    static final class VarianceLifecycleWriter extends Writer {
        private final VarianceLifecycleServiceGrpc.VarianceLifecycleServiceBlockingStub stub;

        VarianceLifecycleWriter(ChannelRegistry channels) {
            this.stub = VarianceLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.VarianceLifecycleService"));
        }

        @Override
        protected void perform(Entry entry) {
            stub.activateVariance(ActivateVarianceRequest.newBuilder()
                    .setVarianceId(entry.nextPageToken())
                    .setReason(entry.correlationId())
                    .setDetails(ActivateVarianceRequest.Details.newBuilder().setReasonCode(entry.status()))
                    .build());
        }
    }

    /** Hands entries to acme.compliance.v1.ControlLifecycleService. */
    static final class ControlLifecycleWriter extends Writer {
        private final ControlLifecycleServiceGrpc.ControlLifecycleServiceBlockingStub stub;

        ControlLifecycleWriter(ChannelRegistry channels) {
            this.stub = ControlLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.ControlLifecycleService"));
        }

        @Override
        protected void perform(Entry entry) {
            stub.expireControl(ExpireControlRequest.newBuilder().setControlId(entry.status()).build());
        }
    }

    /** Passes entries to acme.appointments.v1.AppointmentQueryService. */
    static final class AppointmentQueryWriter extends Writer {
        private final AppointmentQueryServiceGrpc.AppointmentQueryServiceBlockingStub stub;

        AppointmentQueryWriter(ChannelRegistry channels) {
            this.stub = AppointmentQueryServiceGrpc.newBlockingStub(channels.lookup("acme.appointments.v1.AppointmentQueryService"));
        }

        @Override
        protected void perform(Entry entry) {
            stub.peekAppointment(PeekAppointmentRequest.newBuilder().setAppointmentId(entry.nextPageToken()).build());
        }
    }

    /** Hands entries to acme.ledger.v1.FiscalPeriodHistoryService. */
    static final class FiscalPeriodHistoryWriter extends Writer {
        private final FiscalPeriodHistoryServiceGrpc.FiscalPeriodHistoryServiceBlockingStub stub;

        FiscalPeriodHistoryWriter(ChannelRegistry channels) {
            this.stub = FiscalPeriodHistoryServiceGrpc.newBlockingStub(channels.lookup("acme.ledger.v1.FiscalPeriodHistoryService"));
        }

        @Override
        protected void perform(Entry entry) {
            stub.pruneFiscalPeriodVersions(PruneFiscalPeriodVersionsRequest.newBuilder()
                    .setEtag(entry.status())
                    .setReason(entry.correlationId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = CorporateEventServiceGrpc.newBlockingStub(channels.lookup("acme.corporateevents.v1.CorporateEventService"));
        var reply = upstream.searchCorporateEvents(SearchCorporateEventsRequest.newBuilder().setOrderBy("live-backfill-corporate-events-id").build());
        Entry entry = new Entry(
                reply.getResult().getCorrelationId(),
                reply.getResult().getStatus(),
                Text.normalize(reply.getPageInfo().getNextPageToken()));
        Writer writer = new ControlLifecycleWriter(channels);
        writer.write(entry);
    }
}
