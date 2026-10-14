package com.acme.finance.ops.taxopsrelay;

import com.acme.common.v1.PageRequest;
import com.acme.customers.v1.CountHouseholdsRequest;
import com.acme.customers.v1.HouseholdQueryServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.invoicing.v1.EInvoiceApprovalServiceGrpc;
import com.acme.invoicing.v1.GetEInvoiceApprovalStatusRequest;
import com.acme.ledger.v1.BrowseLedgerAccountsRequest;
import com.acme.ledger.v1.LedgerAccountQueryServiceGrpc;
import com.acme.lending.v1.Collateral;
import com.acme.lending.v1.CollateralValidationServiceGrpc;
import com.acme.lending.v1.ValidateCollateralRequest;
import com.acme.merchandising.v1.CollectionQueryServiceGrpc;
import com.acme.merchandising.v1.CountCollectionsRequest;
import java.util.List;

/** Reads acme.customers.v1.HouseholdQueryService/CountHouseholds and hands what it keeps to the handoff of its kind. */
final class RouteHouseholdsId {
    private RouteHouseholdsId() {}

    /** What the job keeps of each CountHouseholds response. */
    record Entry(String correlationId, String status, String message) {}

    /** Where the job hands each entry. */
    interface Handoff {
        void deliver(Entry entry);
    }

    /** Writes entries to acme.ledger.v1.LedgerAccountQueryService. */
    static final class LedgerAccountQueryHandoff implements Handoff {
        private final LedgerAccountQueryServiceGrpc.LedgerAccountQueryServiceBlockingStub stub;

        LedgerAccountQueryHandoff(ChannelRegistry channels) {
            this.stub = LedgerAccountQueryServiceGrpc.newBlockingStub(channels.lookup("acme.ledger.v1.LedgerAccountQueryService"));
        }

        @Override
        public void deliver(Entry entry) {
            stub.browseLedgerAccounts(BrowseLedgerAccountsRequest.newBuilder()
                    .setPage(PageRequest.newBuilder().setPageToken(entry.correlationId()))
                    .setFilter(BrowseLedgerAccountsRequest.Filter.newBuilder().setRegion(entry.message()))
                    .build());
        }
    }

    /** Writes entries to acme.invoicing.v1.EInvoiceApprovalService. */
    static final class EInvoiceApprovalHandoff implements Handoff {
        private final EInvoiceApprovalServiceGrpc.EInvoiceApprovalServiceBlockingStub stub;

        EInvoiceApprovalHandoff(ChannelRegistry channels) {
            this.stub = EInvoiceApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.EInvoiceApprovalService"));
        }

        @Override
        public void deliver(Entry entry) {
            stub.getEInvoiceApprovalStatus(GetEInvoiceApprovalStatusRequest.newBuilder()
                    .setEInvoiceId(entry.correlationId())
                    .build());
        }
    }

    /** Writes entries to acme.lending.v1.CollateralValidationService. */
    static final class CollateralValidationHandoff implements Handoff {
        private final CollateralValidationServiceGrpc.CollateralValidationServiceBlockingStub stub;

        CollateralValidationHandoff(ChannelRegistry channels) {
            this.stub = CollateralValidationServiceGrpc.newBlockingStub(channels.lookup("acme.lending.v1.CollateralValidationService"));
        }

        @Override
        public void deliver(Entry entry) {
            stub.validateCollateral(ValidateCollateralRequest.newBuilder()
                    .setCollateral(Collateral.newBuilder().setName(entry.message()))
                    .setCollateralId(entry.status())
                    .setDetails(ValidateCollateralRequest.Details.newBuilder().setLocale(entry.correlationId()))
                    .build());
        }
    }

    /** Hands entries to acme.merchandising.v1.CollectionQueryService. */
    static final class CollectionQueryHandoff implements Handoff {
        private final CollectionQueryServiceGrpc.CollectionQueryServiceBlockingStub stub;

        CollectionQueryHandoff(ChannelRegistry channels) {
            this.stub = CollectionQueryServiceGrpc.newBlockingStub(channels.lookup("acme.merchandising.v1.CollectionQueryService"));
        }

        @Override
        public void deliver(Entry entry) {
            stub.countCollections(CountCollectionsRequest.newBuilder()
                    .setPage(PageRequest.newBuilder().setPageToken(entry.message()))
                    .setFilter(CountCollectionsRequest.Filter.newBuilder().setQuery(entry.correlationId()).setOwnerId(entry.status()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = HouseholdQueryServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.HouseholdQueryService"));
        var reply = origin.countHouseholds(CountHouseholdsRequest.newBuilder().setOrderBy("default-route-households-id").build());
        Entry entry = new Entry(
                reply.getResult().getCorrelationId(),
                reply.getResult().getStatus(),
                reply.getResult().getMessage());
        List<Handoff> chain = List.of(
                new LedgerAccountQueryHandoff(channels),
                new EInvoiceApprovalHandoff(channels),
                new CollateralValidationHandoff(channels),
                new CollectionQueryHandoff(channels));
        chain.get(3).deliver(entry);
    }
}
