package com.acme.finance.ops.taxopsrelay;

import com.acme.banking.v1.Mandate;
import com.acme.banking.v1.MandateCalculationServiceGrpc;
import com.acme.banking.v1.QuoteMandateRequest;
import com.acme.campaigns.v1.MarketingCampaignQueryServiceGrpc;
import com.acme.campaigns.v1.SuggestMarketingCampaignsRequest;
import com.acme.compliance.v1.ComplianceCaseApprovalServiceGrpc;
import com.acme.compliance.v1.GetComplianceCaseApprovalStatusRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.modelregistry.v1.CountRegisteredModelsRequest;
import com.acme.modelregistry.v1.RegisteredModelQueryServiceGrpc;
import java.util.List;

/** Reads acme.modelregistry.v1.RegisteredModelQueryService/CountRegisteredModels and hands what it keeps to the destination of its kind. */
final class RouteRegisteredModelsMessage {
    private RouteRegisteredModelsMessage() {}

    /** What the job keeps of each CountRegisteredModels response. */
    record Entry(String message, String status, String correlationId) {}

    /** Where the job hands each item. */
    interface Destination {
        void push(Entry item);
    }

    /** Writes items to acme.campaigns.v1.MarketingCampaignQueryService. */
    static final class MarketingCampaignQueryDestination implements Destination {
        private final MarketingCampaignQueryServiceGrpc.MarketingCampaignQueryServiceBlockingStub stub;

        MarketingCampaignQueryDestination(ChannelRegistry channels) {
            this.stub = MarketingCampaignQueryServiceGrpc.newBlockingStub(channels.lookup("acme.campaigns.v1.MarketingCampaignQueryService"));
        }

        @Override
        public void push(Entry item) {
            stub.suggestMarketingCampaigns(SuggestMarketingCampaignsRequest.newBuilder()
                    .setFilter(SuggestMarketingCampaignsRequest.Filter.newBuilder().setRegion(item.message()))
                    .build());
        }
    }

    /** Passes items to acme.compliance.v1.ComplianceCaseApprovalService. */
    static final class ComplianceCaseApprovalDestination implements Destination {
        private final ComplianceCaseApprovalServiceGrpc.ComplianceCaseApprovalServiceBlockingStub stub;

        ComplianceCaseApprovalDestination(ChannelRegistry channels) {
            this.stub = ComplianceCaseApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.ComplianceCaseApprovalService"));
        }

        @Override
        public void push(Entry item) {
            stub.getComplianceCaseApprovalStatus(GetComplianceCaseApprovalStatusRequest.newBuilder()
                    .setComplianceCaseId(item.status())
                    .build());
        }
    }

    /** Hands items to acme.banking.v1.MandateCalculationService. */
    static final class MandateCalculationDestination implements Destination {
        private final MandateCalculationServiceGrpc.MandateCalculationServiceBlockingStub stub;

        MandateCalculationDestination(ChannelRegistry channels) {
            this.stub = MandateCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.banking.v1.MandateCalculationService"));
        }

        @Override
        public void push(Entry item) {
            stub.quoteMandate(QuoteMandateRequest.newBuilder()
                    .setMandate(Mandate.newBuilder().setNumber(item.message()).setMandateId(item.correlationId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = RegisteredModelQueryServiceGrpc.newBlockingStub(channels.lookup("acme.modelregistry.v1.RegisteredModelQueryService"));
        var response = upstream.countRegisteredModels(CountRegisteredModelsRequest.newBuilder().setOrderBy("default-route-registered-models-message").build());
        Entry item = new Entry(
                response.getResult().getMessage(),
                response.getResult().getStatus(),
                response.getResult().getCorrelationId());
        for (Destination destination : List.of(
                new MarketingCampaignQueryDestination(channels),
                new ComplianceCaseApprovalDestination(channels),
                new MandateCalculationDestination(channels))) {
            destination.push(item);
        }
    }
}
