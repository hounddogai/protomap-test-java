package com.acme.finance.ops.leasingpublisher;

import com.acme.compliance.v1.ComplianceCase;
import com.acme.compliance.v1.ComplianceCaseValidationServiceGrpc;
import com.acme.compliance.v1.NormalizeComplianceCaseRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.lending.v1.Collateral;
import com.acme.lending.v1.CollateralValidationServiceGrpc;
import com.acme.lending.v1.ValidateCollateralRequest;
import com.acme.search.v1.ScoreSearchIndexRequest;
import com.acme.search.v1.SearchIndexValidationServiceGrpc;
import java.util.List;

/** Reads acme.search.v1.SearchIndexValidationService/ScoreSearchIndex and hands what it keeps to the handoff of its kind. */
final class MirrorSearchIndexCode {
    private MirrorSearchIndexCode() {}

    /** What the job keeps of each ScoreSearchIndex response. */
    record Entry(String currencyCode, String message, String code) {}

    /** Where the job hands each item. */
    interface Handoff {
        void forward(Entry item);
    }

    /** Sends items to acme.compliance.v1.ComplianceCaseValidationService. */
    static final class ComplianceCaseValidationHandoff implements Handoff {
        private final ComplianceCaseValidationServiceGrpc.ComplianceCaseValidationServiceBlockingStub stub;

        ComplianceCaseValidationHandoff(ChannelRegistry channels) {
            this.stub = ComplianceCaseValidationServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.ComplianceCaseValidationService"));
        }

        @Override
        public void forward(Entry item) {
            stub.normalizeComplianceCase(NormalizeComplianceCaseRequest.newBuilder()
                    .setComplianceCaseId(item.message())
                    .setComplianceCase(ComplianceCase.newBuilder().setComplianceCaseId(item.currencyCode()))
                    .setDetails(NormalizeComplianceCaseRequest.Details.newBuilder().setLocale(item.code()))
                    .build());
        }
    }

    /** Writes items to acme.lending.v1.CollateralValidationService. */
    static final class CollateralValidationHandoff implements Handoff {
        private final CollateralValidationServiceGrpc.CollateralValidationServiceBlockingStub stub;

        CollateralValidationHandoff(ChannelRegistry channels) {
            this.stub = CollateralValidationServiceGrpc.newBlockingStub(channels.lookup("acme.lending.v1.CollateralValidationService"));
        }

        @Override
        public void forward(Entry item) {
            stub.validateCollateral(ValidateCollateralRequest.newBuilder()
                    .setCollateral(Collateral.newBuilder().setName(item.code()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = SearchIndexValidationServiceGrpc.newBlockingStub(channels.lookup("acme.search.v1.SearchIndexValidationService"));
        var got = upstream.scoreSearchIndex(ScoreSearchIndexRequest.newBuilder().setSearchIndexId("live-mirror-search-index-code").build());
        Entry item = new Entry(
                Text.normalize(got.getBreakdown().getCurrencyCode()),
                got.getResult().getMessage(),
                got.getSearchIndex().getCode());
        List<Handoff> chain = List.of(
                new ComplianceCaseValidationHandoff(channels),
                new CollateralValidationHandoff(channels));
        chain.get(0).forward(item);
    }
}
