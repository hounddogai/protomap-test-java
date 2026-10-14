package com.acme.finance.ops.taxopssweeper;

import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.PolicyCalculationServiceGrpc;
import com.acme.insurance.v1.QuotePolicyRequest;
import com.acme.search.v1.SearchIndex;
import com.acme.search.v1.SearchIndexServiceGrpc;
import com.acme.search.v1.UpdateSearchIndexRequest;

/** Reads acme.insurance.v1.PolicyCalculationService/QuotePolicy and hands what it keeps to acme.search.v1.SearchIndexService. */
final class BackfillPolicyId {
    private BackfillPolicyId() {}

    /** What the job keeps of each QuotePolicy response. */
    record Snapshot(String policyId, String status) {}

    /** Passes snapshots to acme.search.v1.SearchIndexService. */
    static final class SearchIndexHandoff {
        private final SearchIndexServiceGrpc.SearchIndexServiceBlockingStub stub;

        SearchIndexHandoff(ChannelRegistry channels) {
            this.stub = SearchIndexServiceGrpc.newBlockingStub(channels.lookup("acme.search.v1.SearchIndexService"));
        }

        void send(Snapshot snapshot) {
            stub.updateSearchIndex(UpdateSearchIndexRequest.newBuilder()
                    .setSearchIndex(SearchIndex.newBuilder().setSearchIndexId(snapshot.policyId()).setCode(snapshot.status()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = PolicyCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.PolicyCalculationService"));
        var reply = origin.quotePolicy(QuotePolicyRequest.newBuilder().setPolicyId("nightly-backfill-policy-id").build());
        Snapshot snapshot = new Snapshot(
                Text.normalize(reply.getPolicy().getPolicyId()),
                reply.getResult().getStatus());
        new SearchIndexHandoff(channels).send(snapshot);
    }
}
