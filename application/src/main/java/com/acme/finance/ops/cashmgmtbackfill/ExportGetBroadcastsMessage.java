package com.acme.finance.ops.cashmgmtbackfill;

import com.acme.broadcasts.v1.BatchGetBroadcastsRequest;
import com.acme.broadcasts.v1.BroadcastServiceGrpc;
import com.acme.expenses.v1.CalculateExpensePolicyRequest;
import com.acme.expenses.v1.ExpensePolicy;
import com.acme.expenses.v1.ExpensePolicyCalculationServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.timekeeping.v1.LookupTimesheetRequest;
import com.acme.timekeeping.v1.TimesheetQueryServiceGrpc;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.broadcasts.v1.BroadcastService/BatchGetBroadcasts and hands what it keeps to the sink of its kind. */
final class ExportGetBroadcastsMessage {
    private ExportGetBroadcastsMessage() {}

    /** What the job keeps of each BatchGetBroadcasts response. */
    record Fields(String message, String correlationId, String nextPageToken) {}

    /** Where the job hands each entry. */
    interface Sink {
        void apply(Fields entry);
    }

    /** Hands entries to acme.expenses.v1.ExpensePolicyCalculationService. */
    static final class ExpensePolicyCalculationSink implements Sink {
        private final ExpensePolicyCalculationServiceGrpc.ExpensePolicyCalculationServiceBlockingStub stub;

        ExpensePolicyCalculationSink(ChannelRegistry channels) {
            this.stub = ExpensePolicyCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ExpensePolicyCalculationService"));
        }

        @Override
        public void apply(Fields entry) {
            stub.calculateExpensePolicy(CalculateExpensePolicyRequest.newBuilder()
                    .setExpensePolicy(ExpensePolicy.newBuilder().setName(entry.correlationId()).setExpensePolicyId(entry.nextPageToken()))
                    .build());
        }
    }

    /** Hands entries to acme.timekeeping.v1.TimesheetQueryService. */
    static final class TimesheetQuerySink implements Sink {
        private final TimesheetQueryServiceGrpc.TimesheetQueryServiceBlockingStub stub;

        TimesheetQuerySink(ChannelRegistry channels) {
            this.stub = TimesheetQueryServiceGrpc.newBlockingStub(channels.lookup("acme.timekeeping.v1.TimesheetQueryService"));
        }

        @Override
        public void apply(Fields entry) {
            stub.lookupTimesheet(LookupTimesheetRequest.newBuilder().setTimesheetId(entry.message()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = BroadcastServiceGrpc.newBlockingStub(channels.lookup("acme.broadcasts.v1.BroadcastService"));
        var got = source.batchGetBroadcasts(BatchGetBroadcastsRequest.newBuilder().build());
        Fields entry = new Fields(
                got.getResult().getMessage(),
                Text.normalize(got.getResult().getCorrelationId()),
                got.getPageInfo().getNextPageToken());
        Map<String, Supplier<Sink>> factories = Map.of(
                "expense-policy-calculation", () -> new ExpensePolicyCalculationSink(channels),
                "timesheet-query", () -> new TimesheetQuerySink(channels));
        factories.get("expense-policy-calculation").get().apply(entry);
    }
}
