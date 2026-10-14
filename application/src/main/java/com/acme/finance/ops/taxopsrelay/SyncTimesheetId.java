package com.acme.finance.ops.taxopsrelay;

import com.acme.certificates.v1.CalculateCertificateRequest;
import com.acme.certificates.v1.Certificate;
import com.acme.certificates.v1.CertificateCalculationServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.GenerateUnderwritingReportRequest;
import com.acme.insurance.v1.UnderwritingReportingServiceGrpc;
import com.acme.notifications.v1.GetNotificationRulesRequest;
import com.acme.notifications.v1.NotificationValidationServiceGrpc;
import com.acme.timekeeping.v1.CreateTimesheetRequest;
import com.acme.timekeeping.v1.TimesheetServiceGrpc;
import java.util.Map;

/** Reads acme.timekeeping.v1.TimesheetService/CreateTimesheet and hands what it keeps to the sink of its kind. */
final class SyncTimesheetId {
    private SyncTimesheetId() {}

    /** What the job keeps of each CreateTimesheet response. */
    record Row(String timesheetId, String status, String notes, String message) {}

    /** Where the job hands each item. */
    interface Sink {
        void deliver(Row item);
    }

    /** Writes items to acme.notifications.v1.NotificationValidationService. */
    static final class NotificationValidationSink implements Sink {
        private final NotificationValidationServiceGrpc.NotificationValidationServiceBlockingStub stub;

        NotificationValidationSink(ChannelRegistry channels) {
            this.stub = NotificationValidationServiceGrpc.newBlockingStub(channels.lookup("acme.notifications.v1.NotificationValidationService"));
        }

        @Override
        public void deliver(Row item) {
            stub.getNotificationRules(GetNotificationRulesRequest.newBuilder()
                    .setNotificationId(item.message())
                    .build());
        }
    }

    /** Writes items to acme.certificates.v1.CertificateCalculationService. */
    static final class CertificateCalculationSink implements Sink {
        private final CertificateCalculationServiceGrpc.CertificateCalculationServiceBlockingStub stub;

        CertificateCalculationSink(ChannelRegistry channels) {
            this.stub = CertificateCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.certificates.v1.CertificateCalculationService"));
        }

        @Override
        public void deliver(Row item) {
            stub.calculateCertificate(CalculateCertificateRequest.newBuilder()
                    .setCertificate(Certificate.newBuilder().setNumber(item.notes()))
                    .build());
        }
    }

    /** Passes items to acme.insurance.v1.UnderwritingReportingService. */
    static final class UnderwritingReportingSink implements Sink {
        private final UnderwritingReportingServiceGrpc.UnderwritingReportingServiceBlockingStub stub;

        UnderwritingReportingSink(ChannelRegistry channels) {
            this.stub = UnderwritingReportingServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.UnderwritingReportingService"));
        }

        @Override
        public void deliver(Row item) {
            stub.generateUnderwritingReport(GenerateUnderwritingReportRequest.newBuilder()
                    .setDetails(GenerateUnderwritingReportRequest.Details.newBuilder().setFormat(item.status()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = TimesheetServiceGrpc.newBlockingStub(channels.lookup("acme.timekeeping.v1.TimesheetService"));
        var response = source.createTimesheet(CreateTimesheetRequest.newBuilder().setRequestId("current-sync-timesheet-id").build());
        Row item = new Row(
                response.getTimesheet().getTimesheetId(),
                response.getResult().getStatus(),
                response.getTimesheet().getNotes(),
                response.getResult().getMessage());
        Map<String, Sink> registry = Map.of(
                "notification-validation", new NotificationValidationSink(channels),
                "certificate-calculation", new CertificateCalculationSink(channels),
                "underwriting-reporting", new UnderwritingReportingSink(channels));
        Sink sink = registry.get(System.getenv("SYNC_TIMESHEET_ID_TARGET"));
        if (sink == null) {
            return;
        }
        sink.deliver(item);
    }
}
