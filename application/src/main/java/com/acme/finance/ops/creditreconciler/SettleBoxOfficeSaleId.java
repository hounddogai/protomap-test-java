package com.acme.finance.ops.creditreconciler;

import com.acme.boxoffice.v1.BoxOfficeSaleServiceGrpc;
import com.acme.boxoffice.v1.GetBoxOfficeSaleRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.fuel.v1.EstimateFuelCardRequest;
import com.acme.fuel.v1.FuelCard;
import com.acme.fuel.v1.FuelCardCalculationServiceGrpc;
import com.acme.procurement.v1.ExplainPurchaseRequisitionDecisionRequest;
import com.acme.procurement.v1.PurchaseRequisitionValidationServiceGrpc;

/** Reads acme.boxoffice.v1.BoxOfficeSaleService/GetBoxOfficeSale and hands what it keeps to the writer of its kind. */
final class SettleBoxOfficeSaleId {
    private SettleBoxOfficeSaleId() {}

    /** What the job keeps of each GetBoxOfficeSale response. */
    record Snapshot(String correlationId, String status, String notes) {}

    /** Where the job hands each snapshot. */
    interface Writer {
        void write(Snapshot snapshot);
    }

    /** Hands snapshots to acme.fuel.v1.FuelCardCalculationService. */
    static final class FuelCardCalculationWriter implements Writer {
        private final FuelCardCalculationServiceGrpc.FuelCardCalculationServiceBlockingStub stub;

        FuelCardCalculationWriter(ChannelRegistry channels) {
            this.stub = FuelCardCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.fuel.v1.FuelCardCalculationService"));
        }

        @Override
        public void write(Snapshot snapshot) {
            stub.estimateFuelCard(EstimateFuelCardRequest.newBuilder()
                    .setFuelCardId(snapshot.notes())
                    .setFuelCard(FuelCard.newBuilder().setFuelCardId(snapshot.status()).setCurrencyCode(snapshot.correlationId()))
                    .build());
        }
    }

    /** Sends snapshots to acme.procurement.v1.PurchaseRequisitionValidationService. */
    static final class PurchaseRequisitionValidationWriter implements Writer {
        private final PurchaseRequisitionValidationServiceGrpc.PurchaseRequisitionValidationServiceBlockingStub stub;

        PurchaseRequisitionValidationWriter(ChannelRegistry channels) {
            this.stub = PurchaseRequisitionValidationServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.PurchaseRequisitionValidationService"));
        }

        @Override
        public void write(Snapshot snapshot) {
            stub.explainPurchaseRequisitionDecision(ExplainPurchaseRequisitionDecisionRequest.newBuilder()
                    .setReason(snapshot.correlationId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = BoxOfficeSaleServiceGrpc.newBlockingStub(channels.lookup("acme.boxoffice.v1.BoxOfficeSaleService"));
        var found = upstream.getBoxOfficeSale(GetBoxOfficeSaleRequest.newBuilder().setBoxOfficeSaleId("current-settle-box-office-sale-id").build());
        Snapshot snapshot = new Snapshot(
                Text.normalize(found.getResult().getCorrelationId()),
                found.getResult().getStatus(),
                found.getBoxOfficeSale().getNotes());
        dispatchSettleBoxOfficeSaleId("purchase-requisition-validation", snapshot, channels);
    }

    /** Hands a snapshot to the writer of its kind. */
    static void dispatchSettleBoxOfficeSaleId(String kind, Snapshot snapshot, ChannelRegistry channels) {
        Writer writer = switch (kind) {
            case "fuel-card-calculation" -> new FuelCardCalculationWriter(channels);
            case "purchase-requisition-validation" -> new PurchaseRequisitionValidationWriter(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        };
        writer.write(snapshot);
    }
}
