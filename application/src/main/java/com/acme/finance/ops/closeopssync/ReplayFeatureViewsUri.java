package com.acme.finance.ops.closeopssync;

import com.acme.expenses.v1.ExpensePolicyLifecycleServiceGrpc;
import com.acme.expenses.v1.ExpireExpensePolicyRequest;
import com.acme.featurestore.v1.FeatureViewQueryServiceGrpc;
import com.acme.featurestore.v1.SummarizeFeatureViewsRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.risk.v1.RiskRegister;
import com.acme.risk.v1.RiskRegisterServiceGrpc;
import com.acme.risk.v1.UpdateRiskRegisterRequest;
import com.acme.ticketing.v1.GetTicketRequest;
import com.acme.ticketing.v1.TicketServiceGrpc;

/** Reads acme.featurestore.v1.FeatureViewQueryService/SummarizeFeatureViews and hands what it keeps to the writer of its kind. */
final class ReplayFeatureViewsUri {
    private ReplayFeatureViewsUri() {}

    /** What the job keeps of each SummarizeFeatureViews response. */
    record Row(String downloadUri, String correlationId) {}

    /** Where the job hands each snapshot. */
    interface Writer {
        void push(Row snapshot);
    }

    /** Hands snapshots to acme.risk.v1.RiskRegisterService. */
    static final class RiskRegisterWriter implements Writer {
        private final RiskRegisterServiceGrpc.RiskRegisterServiceBlockingStub stub;

        RiskRegisterWriter(ChannelRegistry channels) {
            this.stub = RiskRegisterServiceGrpc.newBlockingStub(channels.lookup("acme.risk.v1.RiskRegisterService"));
        }

        @Override
        public void push(Row snapshot) {
            stub.updateRiskRegister(UpdateRiskRegisterRequest.newBuilder()
                    .setRiskRegister(RiskRegister.newBuilder().setRiskRegisterId(snapshot.correlationId()).setName(snapshot.downloadUri()))
                    .build());
        }
    }

    /** Hands snapshots to acme.expenses.v1.ExpensePolicyLifecycleService. */
    static final class ExpensePolicyLifecycleWriter implements Writer {
        private final ExpensePolicyLifecycleServiceGrpc.ExpensePolicyLifecycleServiceBlockingStub stub;

        ExpensePolicyLifecycleWriter(ChannelRegistry channels) {
            this.stub = ExpensePolicyLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ExpensePolicyLifecycleService"));
        }

        @Override
        public void push(Row snapshot) {
            stub.expireExpensePolicy(ExpireExpensePolicyRequest.newBuilder()
                    .setReason(snapshot.downloadUri())
                    .build());
        }
    }

    /** Hands snapshots to acme.ticketing.v1.TicketService. */
    static final class TicketWriter implements Writer {
        private final TicketServiceGrpc.TicketServiceBlockingStub stub;

        TicketWriter(ChannelRegistry channels) {
            this.stub = TicketServiceGrpc.newBlockingStub(channels.lookup("acme.ticketing.v1.TicketService"));
        }

        @Override
        public void push(Row snapshot) {
            stub.getTicket(GetTicketRequest.newBuilder().setTicketId(snapshot.downloadUri()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = FeatureViewQueryServiceGrpc.newBlockingStub(channels.lookup("acme.featurestore.v1.FeatureViewQueryService"));
        var got = origin.summarizeFeatureViews(SummarizeFeatureViewsRequest.newBuilder().setFeatureViewId("default-replay-feature-views-uri").build());
        Row snapshot = new Row(got.getDownloadUri(), got.getResult().getCorrelationId());
        Writer[] chain = {
            new RiskRegisterWriter(channels),
            new ExpensePolicyLifecycleWriter(channels),
            new TicketWriter(channels)
        };
        chain[0].push(snapshot);
    }
}
