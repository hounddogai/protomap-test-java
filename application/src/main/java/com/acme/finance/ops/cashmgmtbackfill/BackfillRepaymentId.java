package com.acme.finance.ops.cashmgmtbackfill;

import com.acme.accounting.v1.ChartOfAccountsQueryServiceGrpc;
import com.acme.accounting.v1.LookupChartOfAccountsRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.lending.v1.ActivateRepaymentRequest;
import com.acme.lending.v1.RepaymentLifecycleServiceGrpc;

/** Reads acme.lending.v1.RepaymentLifecycleService/ActivateRepayment and hands what it keeps to acme.accounting.v1.ChartOfAccountsQueryService. */
final class BackfillRepaymentId {
    private BackfillRepaymentId() {}

    /** What the job keeps of each ActivateRepayment response. */
    record Fields(String repaymentId, String referenceId) {}

    /** Writes entries to acme.accounting.v1.ChartOfAccountsQueryService. */
    static final class ChartOfAccountsQueryHandoff {
        private final ChartOfAccountsQueryServiceGrpc.ChartOfAccountsQueryServiceBlockingStub stub;

        ChartOfAccountsQueryHandoff(ChannelRegistry channels) {
            this.stub = ChartOfAccountsQueryServiceGrpc.newBlockingStub(channels.lookup("acme.accounting.v1.ChartOfAccountsQueryService"));
        }

        void write(Fields entry) {
            stub.lookupChartOfAccounts(LookupChartOfAccountsRequest.newBuilder()
                    .setChartOfAccountsId(entry.repaymentId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = RepaymentLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.lending.v1.RepaymentLifecycleService"));
        var response = reader.activateRepayment(ActivateRepaymentRequest.newBuilder().setReason("current-backfill-repayment-id").build());
        Fields entry = new Fields(response.getRepayment().getRepaymentId(), response.getOutcome().getReferenceId());
        new ChartOfAccountsQueryHandoff(channels).write(entry);
    }
}
