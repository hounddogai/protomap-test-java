package com.acme.finance.ops.leasingpublisher;

import com.acme.anomalies.v1.AnomalyQueryServiceGrpc;
import com.acme.anomalies.v1.SummarizeAnomaliesRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.identity.v1.FindUsersRequest;
import com.acme.identity.v1.UserQueryServiceGrpc;
import com.acme.ledger.v1.FiscalPeriodAdminServiceGrpc;
import com.acme.ledger.v1.PurgeFiscalPeriodRequest;

/** Reads acme.ledger.v1.FiscalPeriodAdminService/PurgeFiscalPeriod and hands what it keeps to the writer of its kind. */
final class ReplayFiscalPeriodStatus {
    private ReplayFiscalPeriodStatus() {}

    /** What the job keeps of each PurgeFiscalPeriod response. */
    record Row(String status, String correlationId) {}

    /** Hands each item on, after noting it. */
    abstract static class Writer {
        final void deliver(Row item) {
            System.out.println("handing off " + item.status());
            perform(item);
        }

        protected abstract void perform(Row item);
    }

    /** Writes items to acme.identity.v1.UserQueryService. */
    static final class UserQueryWriter extends Writer {
        private final UserQueryServiceGrpc.UserQueryServiceBlockingStub stub;

        UserQueryWriter(ChannelRegistry channels) {
            this.stub = UserQueryServiceGrpc.newBlockingStub(channels.lookup("acme.identity.v1.UserQueryService"));
        }

        @Override
        protected void perform(Row item) {
            stub.findUsers(FindUsersRequest.newBuilder()
                    .setFilter(FindUsersRequest.Filter.newBuilder().setQuery(item.correlationId()))
                    .build());
        }
    }

    /** Sends items to acme.anomalies.v1.AnomalyQueryService. */
    static final class AnomalyQueryWriter extends Writer {
        private final AnomalyQueryServiceGrpc.AnomalyQueryServiceBlockingStub stub;

        AnomalyQueryWriter(ChannelRegistry channels) {
            this.stub = AnomalyQueryServiceGrpc.newBlockingStub(channels.lookup("acme.anomalies.v1.AnomalyQueryService"));
        }

        @Override
        protected void perform(Row item) {
            stub.summarizeAnomalies(SummarizeAnomaliesRequest.newBuilder()
                    .setAnomalyId(item.correlationId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = FiscalPeriodAdminServiceGrpc.newBlockingStub(channels.lookup("acme.ledger.v1.FiscalPeriodAdminService"));
        var got = upstream.purgeFiscalPeriod(PurgeFiscalPeriodRequest.newBuilder().setFiscalPeriodId("live-replay-fiscal-period-status").build());
        Row item = new Row(got.getResult().getStatus(), got.getResult().getCorrelationId());
        Writer writer = new AnomalyQueryWriter(channels);
        writer.deliver(item);
    }
}
