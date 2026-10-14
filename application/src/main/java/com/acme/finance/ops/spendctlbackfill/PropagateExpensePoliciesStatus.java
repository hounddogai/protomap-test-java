package com.acme.finance.ops.spendctlbackfill;

import com.acme.billing.v1.CompareDunningOptionsRequest;
import com.acme.billing.v1.Dunning;
import com.acme.billing.v1.DunningCalculationServiceGrpc;
import com.acme.expenses.v1.ExpensePolicySyncServiceGrpc;
import com.acme.expenses.v1.SyncExpensePoliciesRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;

/** Reads acme.expenses.v1.ExpensePolicySyncService/SyncExpensePolicies and hands what it keeps to acme.billing.v1.DunningCalculationService. */
final class PropagateExpensePoliciesStatus {
    private PropagateExpensePoliciesStatus() {}

    /** What the job keeps of each SyncExpensePolicies response. */
    record Row(String status, String message, String resultStatus) {}

    /** Writes entries to acme.billing.v1.DunningCalculationService. */
    static final class DunningCalculationWriter {
        private final DunningCalculationServiceGrpc.DunningCalculationServiceBlockingStub stub;

        DunningCalculationWriter(ChannelRegistry channels) {
            this.stub = DunningCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.DunningCalculationService"));
        }

        void push(Row entry) {
            stub.compareDunningOptions(CompareDunningOptionsRequest.newBuilder()
                    .setDunning(Dunning.newBuilder().setDunningId(entry.message()))
                    .setDunningId(entry.resultStatus())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = ExpensePolicySyncServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ExpensePolicySyncService"));
        var reply = source.syncExpensePolicies(SyncExpensePoliciesRequest.newBuilder().setReason("live-propagate-expense-policies-status").build());
        Row entry = new Row(
                reply.getOutcome().getStatus(),
                Text.normalize(reply.getResult().getMessage()),
                reply.getResult().getStatus());
        new DunningCalculationWriter(channels).push(entry);
    }
}
