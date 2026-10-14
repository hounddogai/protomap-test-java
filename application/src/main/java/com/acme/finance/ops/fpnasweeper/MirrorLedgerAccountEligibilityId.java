package com.acme.finance.ops.fpnasweeper;

import com.acme.compliance.v1.PreviewSanctionRequest;
import com.acme.compliance.v1.SanctionValidationServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.BrowsePoliciesRequest;
import com.acme.insurance.v1.PolicyQueryServiceGrpc;
import com.acme.invoicing.v1.EInvoiceCalculationServiceGrpc;
import com.acme.invoicing.v1.RecalculateEInvoicesRequest;
import com.acme.ledger.v1.CheckLedgerAccountEligibilityRequest;
import com.acme.ledger.v1.LedgerAccountValidationServiceGrpc;
import com.acme.workplaces.v1.BuildingCalculationServiceGrpc;
import com.acme.workplaces.v1.GetBuildingRatesRequest;
import java.util.List;

/** Reads acme.ledger.v1.LedgerAccountValidationService/CheckLedgerAccountEligibility and hands what it keeps to the writer of its kind. */
final class MirrorLedgerAccountEligibilityId {
    private MirrorLedgerAccountEligibilityId() {}

    /** What the job keeps of each CheckLedgerAccountEligibility response. */
    record Extract(String correlationId, String status) {}

    /** Where the job hands each item. */
    interface Writer {
        void push(Extract item);
    }

    /** Sends items to acme.compliance.v1.SanctionValidationService. */
    static final class SanctionValidationWriter implements Writer {
        private final SanctionValidationServiceGrpc.SanctionValidationServiceBlockingStub stub;

        SanctionValidationWriter(ChannelRegistry channels) {
            this.stub = SanctionValidationServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.SanctionValidationService"));
        }

        @Override
        public void push(Extract item) {
            stub.previewSanction(PreviewSanctionRequest.newBuilder().setSanctionId(item.correlationId()).build());
        }
    }

    /** Passes items to acme.workplaces.v1.BuildingCalculationService. */
    static final class BuildingCalculationWriter implements Writer {
        private final BuildingCalculationServiceGrpc.BuildingCalculationServiceBlockingStub stub;

        BuildingCalculationWriter(ChannelRegistry channels) {
            this.stub = BuildingCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.workplaces.v1.BuildingCalculationService"));
        }

        @Override
        public void push(Extract item) {
            stub.getBuildingRates(GetBuildingRatesRequest.newBuilder().setBuildingId(item.correlationId()).build());
        }
    }

    /** Sends items to acme.insurance.v1.PolicyQueryService. */
    static final class PolicyQueryWriter implements Writer {
        private final PolicyQueryServiceGrpc.PolicyQueryServiceBlockingStub stub;

        PolicyQueryWriter(ChannelRegistry channels) {
            this.stub = PolicyQueryServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.PolicyQueryService"));
        }

        @Override
        public void push(Extract item) {
            stub.browsePolicies(BrowsePoliciesRequest.newBuilder()
                    .setFilter(BrowsePoliciesRequest.Filter.newBuilder().setQuery(item.correlationId()).setRegion(item.status()))
                    .build());
        }
    }

    /** Writes items to acme.invoicing.v1.EInvoiceCalculationService. */
    static final class EInvoiceCalculationWriter implements Writer {
        private final EInvoiceCalculationServiceGrpc.EInvoiceCalculationServiceBlockingStub stub;

        EInvoiceCalculationWriter(ChannelRegistry channels) {
            this.stub = EInvoiceCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.EInvoiceCalculationService"));
        }

        @Override
        public void push(Extract item) {
            stub.recalculateEInvoices(RecalculateEInvoicesRequest.newBuilder().setEInvoiceId(item.status()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = LedgerAccountValidationServiceGrpc.newBlockingStub(channels.lookup("acme.ledger.v1.LedgerAccountValidationService"));
        var got = origin.checkLedgerAccountEligibility(CheckLedgerAccountEligibilityRequest.newBuilder().setReason("primary-mirror-ledger-account-eligibility-id").build());
        Extract item = new Extract(got.getResult().getCorrelationId(), got.getResult().getStatus());
        for (Writer writer : List.of(
                new SanctionValidationWriter(channels),
                new BuildingCalculationWriter(channels),
                new PolicyQueryWriter(channels),
                new EInvoiceCalculationWriter(channels))) {
            writer.push(item);
        }
    }
}
