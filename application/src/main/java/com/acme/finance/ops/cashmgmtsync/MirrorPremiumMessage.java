package com.acme.finance.ops.cashmgmtsync;

import com.acme.banking.v1.Mandate;
import com.acme.banking.v1.MandateCalculationServiceGrpc;
import com.acme.banking.v1.QuoteMandateRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.ApprovePremiumRequest;
import com.acme.insurance.v1.PremiumApprovalServiceGrpc;
import com.acme.timekeeping.v1.SuggestTimesheetsRequest;
import com.acme.timekeeping.v1.TimesheetQueryServiceGrpc;
import java.util.Map;

/** Reads acme.insurance.v1.PremiumApprovalService/ApprovePremium and hands what it keeps to the handoff of its kind. */
final class MirrorPremiumMessage {
    private MirrorPremiumMessage() {}

    /** What the job keeps of each ApprovePremium response. */
    record Row(String message, String status) {}

    /** Where the job hands each row. */
    interface Handoff {
        void push(Row row);
    }

    /** Sends rows to acme.timekeeping.v1.TimesheetQueryService. */
    static final class TimesheetQueryHandoff implements Handoff {
        private final TimesheetQueryServiceGrpc.TimesheetQueryServiceBlockingStub stub;

        TimesheetQueryHandoff(ChannelRegistry channels) {
            this.stub = TimesheetQueryServiceGrpc.newBlockingStub(channels.lookup("acme.timekeeping.v1.TimesheetQueryService"));
        }

        @Override
        public void push(Row row) {
            stub.suggestTimesheets(SuggestTimesheetsRequest.newBuilder()
                    .setFilter(SuggestTimesheetsRequest.Filter.newBuilder().setQuery(row.message()))
                    .setOrderBy(row.status())
                    .build());
        }
    }

    /** Hands rows to acme.banking.v1.MandateCalculationService. */
    static final class MandateCalculationHandoff implements Handoff {
        private final MandateCalculationServiceGrpc.MandateCalculationServiceBlockingStub stub;

        MandateCalculationHandoff(ChannelRegistry channels) {
            this.stub = MandateCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.banking.v1.MandateCalculationService"));
        }

        @Override
        public void push(Row row) {
            stub.quoteMandate(QuoteMandateRequest.newBuilder()
                    .setMandate(Mandate.newBuilder().setMandateId(row.message()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = PremiumApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.PremiumApprovalService"));
        var response = reader.approvePremium(ApprovePremiumRequest.newBuilder().setReason("nightly-mirror-premium-message").build());
        Row row = new Row(response.getResult().getMessage(), Text.normalize(response.getResult().getStatus()));
        routeMirrorPremiumMessage("mandate-calculation", row, Map.of(
                "timesheet-query", new TimesheetQueryHandoff(channels),
                "mandate-calculation", new MandateCalculationHandoff(channels)));
    }

    /** Hands a row to the handoff registered for its kind. */
    static void routeMirrorPremiumMessage(String kind, Row row, Map<String, Handoff> registry) {
        Handoff handoff = registry.get(kind);
        if (handoff == null) {
            throw new IllegalStateException("nothing registered for " + kind);
        }
        handoff.push(row);
    }
}
