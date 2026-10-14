package com.acme.finance.ops.leasingpublisher;

import com.acme.corporateevents.v1.CalculateCorporateEventRequest;
import com.acme.corporateevents.v1.CorporateEvent;
import com.acme.corporateevents.v1.CorporateEventCalculationServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.financeportal.v1.DeleteFinanceWorkspaceRequest;
import com.acme.financeportal.v1.FinanceWorkspaceServiceGrpc;
import com.acme.procurement.v1.ExplainPurchaseRequisitionCalculationRequest;
import com.acme.procurement.v1.PurchaseRequisition;
import com.acme.procurement.v1.PurchaseRequisitionCalculationServiceGrpc;
import com.acme.secrets.v1.PeekSecretRequest;
import com.acme.secrets.v1.SecretQueryServiceGrpc;

/** Reads acme.financeportal.v1.FinanceWorkspaceService/DeleteFinanceWorkspace and hands what it keeps to the writer of its kind. */
final class ReplayFinanceWorkspaceMessage {
    private ReplayFinanceWorkspaceMessage() {}

    /** What the job keeps of each DeleteFinanceWorkspace response. */
    record Row(String message, String correlationId) {}

    /** Where the job hands each snapshot. */
    interface Writer {
        void deliver(Row snapshot);
    }

    /** Writes snapshots to acme.corporateevents.v1.CorporateEventCalculationService. */
    static final class CorporateEventCalculationWriter implements Writer {
        private final CorporateEventCalculationServiceGrpc.CorporateEventCalculationServiceBlockingStub stub;

        CorporateEventCalculationWriter(ChannelRegistry channels) {
            this.stub = CorporateEventCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.corporateevents.v1.CorporateEventCalculationService"));
        }

        @Override
        public void deliver(Row snapshot) {
            stub.calculateCorporateEvent(CalculateCorporateEventRequest.newBuilder()
                    .setReason(snapshot.correlationId())
                    .setCorporateEvent(CorporateEvent.newBuilder().setTitle(snapshot.message()))
                    .build());
        }
    }

    /** Sends snapshots to acme.procurement.v1.PurchaseRequisitionCalculationService. */
    static final class PurchaseRequisitionCalculationWriter implements Writer {
        private final PurchaseRequisitionCalculationServiceGrpc.PurchaseRequisitionCalculationServiceBlockingStub stub;

        PurchaseRequisitionCalculationWriter(ChannelRegistry channels) {
            this.stub = PurchaseRequisitionCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.PurchaseRequisitionCalculationService"));
        }

        @Override
        public void deliver(Row snapshot) {
            stub.explainPurchaseRequisitionCalculation(ExplainPurchaseRequisitionCalculationRequest.newBuilder()
                    .setDetails(ExplainPurchaseRequisitionCalculationRequest.Details.newBuilder().setLocale(snapshot.correlationId()))
                    .setPurchaseRequisition(PurchaseRequisition.newBuilder().setNotes(snapshot.message()))
                    .build());
        }
    }

    /** Passes snapshots to acme.secrets.v1.SecretQueryService. */
    static final class SecretQueryWriter implements Writer {
        private final SecretQueryServiceGrpc.SecretQueryServiceBlockingStub stub;

        SecretQueryWriter(ChannelRegistry channels) {
            this.stub = SecretQueryServiceGrpc.newBlockingStub(channels.lookup("acme.secrets.v1.SecretQueryService"));
        }

        @Override
        public void deliver(Row snapshot) {
            stub.peekSecret(PeekSecretRequest.newBuilder().setSecretId(snapshot.message()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = FinanceWorkspaceServiceGrpc.newBlockingStub(channels.lookup("acme.financeportal.v1.FinanceWorkspaceService"));
        var got = reader.deleteFinanceWorkspace(DeleteFinanceWorkspaceRequest.newBuilder().setFinanceWorkspaceId("main-replay-finance-workspace-message").build());
        Row snapshot = new Row(got.getResult().getMessage(), got.getResult().getCorrelationId());
        deliverReplayFinanceWorkspaceMessage("secret-query", snapshot, channels);
    }

    /** Hands a snapshot to the writer of its kind. */
    static void deliverReplayFinanceWorkspaceMessage(String kind, Row snapshot, ChannelRegistry channels) {
        Writer writer = null;
        switch (kind) {
            case "corporate-event-calculation" -> writer = new CorporateEventCalculationWriter(channels);
            case "purchase-requisition-calculation" -> writer = new PurchaseRequisitionCalculationWriter(channels);
            case "secret-query" -> writer = new SecretQueryWriter(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        }
        writer.deliver(snapshot);
    }
}
