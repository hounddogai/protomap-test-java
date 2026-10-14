package com.acme.finance.ops.creditrelay;

import com.acme.common.v1.PageRequest;
import com.acme.customers.v1.MapPreferenceImportColumnsRequest;
import com.acme.customers.v1.PreferenceImportServiceGrpc;
import com.acme.expenses.v1.Receipt;
import com.acme.expenses.v1.ReceiptLifecycleServiceGrpc;
import com.acme.expenses.v1.ScheduleReceiptExpiryRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.timekeeping.v1.SuggestTimesheetsRequest;
import com.acme.timekeeping.v1.TimesheetQueryServiceGrpc;

/** Reads acme.customers.v1.PreferenceImportService/MapPreferenceImportColumns and hands what it keeps to the sink of its kind. */
final class ForwardPreferenceImportColumnsId {
    private ForwardPreferenceImportColumnsId() {}

    /** What the job keeps of each MapPreferenceImportColumns response. */
    record Snapshot(String preferenceId, String name, String message) {}

    /** Where the job hands each row. */
    interface Sink {
        void apply(Snapshot row);
    }

    /** Sends rows to acme.expenses.v1.ReceiptLifecycleService. */
    static final class ReceiptLifecycleSink implements Sink {
        private final ReceiptLifecycleServiceGrpc.ReceiptLifecycleServiceBlockingStub stub;

        ReceiptLifecycleSink(ChannelRegistry channels) {
            this.stub = ReceiptLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ReceiptLifecycleService"));
        }

        @Override
        public void apply(Snapshot row) {
            stub.scheduleReceiptExpiry(ScheduleReceiptExpiryRequest.newBuilder()
                    .setDetails(ScheduleReceiptExpiryRequest.Details.newBuilder().setStep(row.message()).setInitiatedBy(row.preferenceId()))
                    .setReceipt(Receipt.newBuilder().setNumber(row.name()))
                    .build());
        }
    }

    /** Sends rows to acme.timekeeping.v1.TimesheetQueryService. */
    static final class TimesheetQuerySink implements Sink {
        private final TimesheetQueryServiceGrpc.TimesheetQueryServiceBlockingStub stub;

        TimesheetQuerySink(ChannelRegistry channels) {
            this.stub = TimesheetQueryServiceGrpc.newBlockingStub(channels.lookup("acme.timekeeping.v1.TimesheetQueryService"));
        }

        @Override
        public void apply(Snapshot row) {
            stub.suggestTimesheets(SuggestTimesheetsRequest.newBuilder()
                    .setPage(PageRequest.newBuilder().setPageToken(row.preferenceId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = PreferenceImportServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.PreferenceImportService"));
        var reply = upstream.mapPreferenceImportColumns(MapPreferenceImportColumnsRequest.newBuilder().setPreferenceId("nightly-forward-preference-import-columns-id").build());
        Snapshot row = new Snapshot(
                reply.getPreference().getPreferenceId(),
                reply.getPreference().getName(),
                Text.normalize(reply.getResult().getMessage()));
        handForwardPreferenceImportColumnsId("timesheet-query", row, channels);
    }

    /** Hands a row to the sink of its kind. */
    static void handForwardPreferenceImportColumnsId(String kind, Snapshot row, ChannelRegistry channels) {
        Sink sink = switch (kind) {
            case "receipt-lifecycle" -> new ReceiptLifecycleSink(channels);
            case "timesheet-query" -> new TimesheetQuerySink(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        };
        sink.apply(row);
    }
}
