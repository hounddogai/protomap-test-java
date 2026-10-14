package com.acme.finance.ops.cashmgmtsync;

import com.acme.audit.v1.AuditEvent;
import com.acme.audit.v1.AuditEventValidationServiceGrpc;
import com.acme.audit.v1.ValidateAuditEventRequest;
import com.acme.billing.v1.BillingAccount;
import com.acme.billing.v1.BillingAccountValidationServiceGrpc;
import com.acme.billing.v1.ExplainBillingAccountDecisionRequest;
import com.acme.careplans.v1.CalculateCarePlanRequest;
import com.acme.careplans.v1.CarePlanCalculationServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.itsm.v1.Incident;
import com.acme.itsm.v1.IncidentCalculationServiceGrpc;
import com.acme.itsm.v1.SimulateIncidentRequest;

/** Reads acme.careplans.v1.CarePlanCalculationService/CalculateCarePlan and hands what it keeps to the handoff of its kind. */
final class ReplayCarePlanMessage {
    private ReplayCarePlanMessage() {}

    /** What the job keeps of each CalculateCarePlan response. */
    record Row(String message, String number, String currencyCode, String notes) {}

    /** Where the job hands each snapshot. */
    interface Handoff {
        void deliver(Row snapshot);
    }

    /** Sends snapshots to acme.audit.v1.AuditEventValidationService. */
    static final class AuditEventValidationHandoff implements Handoff {
        private final AuditEventValidationServiceGrpc.AuditEventValidationServiceBlockingStub stub;

        AuditEventValidationHandoff(ChannelRegistry channels) {
            this.stub = AuditEventValidationServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.AuditEventValidationService"));
        }

        @Override
        public void deliver(Row snapshot) {
            stub.validateAuditEvent(ValidateAuditEventRequest.newBuilder()
                    .setAuditEvent(AuditEvent.newBuilder().setAuditEventId(snapshot.currencyCode()).setCorrelationId(snapshot.message()))
                    .build());
        }
    }

    /** Hands snapshots to acme.itsm.v1.IncidentCalculationService. */
    static final class IncidentCalculationHandoff implements Handoff {
        private final IncidentCalculationServiceGrpc.IncidentCalculationServiceBlockingStub stub;

        IncidentCalculationHandoff(ChannelRegistry channels) {
            this.stub = IncidentCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.itsm.v1.IncidentCalculationService"));
        }

        @Override
        public void deliver(Row snapshot) {
            stub.simulateIncident(SimulateIncidentRequest.newBuilder()
                    .setIncident(Incident.newBuilder().setIncidentId(snapshot.number()))
                    .build());
        }
    }

    /** Writes snapshots to acme.billing.v1.BillingAccountValidationService. */
    static final class BillingAccountValidationHandoff implements Handoff {
        private final BillingAccountValidationServiceGrpc.BillingAccountValidationServiceBlockingStub stub;

        BillingAccountValidationHandoff(ChannelRegistry channels) {
            this.stub = BillingAccountValidationServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.BillingAccountValidationService"));
        }

        @Override
        public void deliver(Row snapshot) {
            stub.explainBillingAccountDecision(ExplainBillingAccountDecisionRequest.newBuilder()
                    .setDetails(ExplainBillingAccountDecisionRequest.Details.newBuilder().setLocale(snapshot.currencyCode()))
                    .setBillingAccount(BillingAccount.newBuilder().setBillingAccountId(snapshot.message()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = CarePlanCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.careplans.v1.CarePlanCalculationService"));
        var reply = origin.calculateCarePlan(CalculateCarePlanRequest.newBuilder().setCarePlanId("primary-replay-care-plan-message").build());
        Row snapshot = new Row(
                reply.getResult().getMessage(),
                reply.getCarePlan().getNumber(),
                reply.getBreakdown().getCurrencyCode(),
                reply.getCarePlan().getNotes());
        Handoff[] chain = {
            new AuditEventValidationHandoff(channels),
            new IncidentCalculationHandoff(channels),
            new BillingAccountValidationHandoff(channels)
        };
        chain[2].deliver(snapshot);
    }
}
