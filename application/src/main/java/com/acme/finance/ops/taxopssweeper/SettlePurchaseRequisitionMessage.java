package com.acme.finance.ops.taxopssweeper;

import com.acme.contracts.v1.ContractClause;
import com.acme.contracts.v1.ContractClauseApprovalServiceGrpc;
import com.acme.contracts.v1.EscalateContractClauseRequest;
import com.acme.customers.v1.NormalizePreferenceRequest;
import com.acme.customers.v1.Preference;
import com.acme.customers.v1.PreferenceValidationServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.procurement.v1.PreviewPurchaseRequisitionRequest;
import com.acme.procurement.v1.PurchaseRequisitionValidationServiceGrpc;
import com.acme.suppliers.v1.CommentSupplierContractApprovalRequest;
import com.acme.suppliers.v1.SupplierContract;
import com.acme.suppliers.v1.SupplierContractApprovalServiceGrpc;
import com.acme.venues.v1.LintVenuesRequest;
import com.acme.venues.v1.Venue;
import com.acme.venues.v1.VenueValidationServiceGrpc;
import java.util.List;

/** Reads acme.procurement.v1.PurchaseRequisitionValidationService/PreviewPurchaseRequisition and hands what it keeps to the destination of its kind. */
final class SettlePurchaseRequisitionMessage {
    private SettlePurchaseRequisitionMessage() {}

    /** What the job keeps of each PreviewPurchaseRequisition response. */
    record Entry(String message, String correlationId, String notes, String referenceId) {}

    /** Where the job hands each row. */
    interface Destination {
        void deliver(Entry row);
    }

    /** Writes rows to acme.customers.v1.PreferenceValidationService. */
    static final class PreferenceValidationDestination implements Destination {
        private final PreferenceValidationServiceGrpc.PreferenceValidationServiceBlockingStub stub;

        PreferenceValidationDestination(ChannelRegistry channels) {
            this.stub = PreferenceValidationServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.PreferenceValidationService"));
        }

        @Override
        public void deliver(Entry row) {
            stub.normalizePreference(NormalizePreferenceRequest.newBuilder()
                    .setPreference(Preference.newBuilder().setDescription(row.notes()).setPreferenceId(row.message()))
                    .build());
        }
    }

    /** Passes rows to acme.suppliers.v1.SupplierContractApprovalService. */
    static final class SupplierContractApprovalDestination implements Destination {
        private final SupplierContractApprovalServiceGrpc.SupplierContractApprovalServiceBlockingStub stub;

        SupplierContractApprovalDestination(ChannelRegistry channels) {
            this.stub = SupplierContractApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.suppliers.v1.SupplierContractApprovalService"));
        }

        @Override
        public void deliver(Entry row) {
            stub.commentSupplierContractApproval(CommentSupplierContractApprovalRequest.newBuilder()
                    .setDetails(CommentSupplierContractApprovalRequest.Details.newBuilder().setComment(row.message()))
                    .setSupplierContract(SupplierContract.newBuilder().setNumber(row.referenceId()))
                    .setSupplierContractId(row.notes())
                    .build());
        }
    }

    /** Hands rows to acme.venues.v1.VenueValidationService. */
    static final class VenueValidationDestination implements Destination {
        private final VenueValidationServiceGrpc.VenueValidationServiceBlockingStub stub;

        VenueValidationDestination(ChannelRegistry channels) {
            this.stub = VenueValidationServiceGrpc.newBlockingStub(channels.lookup("acme.venues.v1.VenueValidationService"));
        }

        @Override
        public void deliver(Entry row) {
            stub.lintVenues(LintVenuesRequest.newBuilder()
                    .setVenue(Venue.newBuilder().setCode(row.notes()))
                    .setDetails(LintVenuesRequest.Details.newBuilder().setLocale(row.referenceId()))
                    .setVenueId(row.correlationId())
                    .build());
        }
    }

    /** Hands rows to acme.contracts.v1.ContractClauseApprovalService. */
    static final class ContractClauseApprovalDestination implements Destination {
        private final ContractClauseApprovalServiceGrpc.ContractClauseApprovalServiceBlockingStub stub;

        ContractClauseApprovalDestination(ChannelRegistry channels) {
            this.stub = ContractClauseApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.contracts.v1.ContractClauseApprovalService"));
        }

        @Override
        public void deliver(Entry row) {
            stub.escalateContractClause(EscalateContractClauseRequest.newBuilder()
                    .setContractClauseId(row.notes())
                    .setContractClause(ContractClause.newBuilder().setName(row.message()))
                    .setReason(row.correlationId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = PurchaseRequisitionValidationServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.PurchaseRequisitionValidationService"));
        var got = reader.previewPurchaseRequisition(PreviewPurchaseRequisitionRequest.newBuilder().setPurchaseRequisitionId("main-settle-purchase-requisition-message").build());
        Entry row = new Entry(
                got.getOutcome().getMessage(),
                got.getResult().getCorrelationId(),
                got.getPurchaseRequisition().getNotes(),
                Text.normalize(got.getOutcome().getReferenceId()));
        for (Destination destination : List.of(
                new PreferenceValidationDestination(channels),
                new SupplierContractApprovalDestination(channels),
                new VenueValidationDestination(channels),
                new ContractClauseApprovalDestination(channels))) {
            destination.deliver(row);
        }
    }
}
