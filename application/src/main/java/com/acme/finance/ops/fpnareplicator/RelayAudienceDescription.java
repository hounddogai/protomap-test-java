package com.acme.finance.ops.fpnareplicator;

import com.acme.audiences.v1.AudienceServiceGrpc;
import com.acme.audiences.v1.GetAudienceRequest;
import com.acme.customers.v1.CustomerWorkflowServiceGrpc;
import com.acme.customers.v1.SignalCustomerWorkflowRequest;
import com.acme.drivers.v1.Driver;
import com.acme.drivers.v1.DriverCalculationServiceGrpc;
import com.acme.drivers.v1.ExplainDriverCalculationRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.risk.v1.DeleteRiskRegisterRequest;
import com.acme.risk.v1.RiskRegisterServiceGrpc;
import com.acme.suppliers.v1.CancelSupplierContractWorkflowRequest;
import com.acme.suppliers.v1.SupplierContract;
import com.acme.suppliers.v1.SupplierContractWorkflowServiceGrpc;
import java.util.Map;

/** Reads acme.audiences.v1.AudienceService/GetAudience and hands what it keeps to the handoff of its kind. */
final class RelayAudienceDescription {
    private RelayAudienceDescription() {}

    /** What the job keeps of each GetAudience response. */
    record Snapshot(String description, String message) {}

    /** Where the job hands each snapshot. */
    interface Handoff {
        void push(Snapshot snapshot);
    }

    /** Sends snapshots to acme.drivers.v1.DriverCalculationService. */
    static final class DriverCalculationHandoff implements Handoff {
        private final DriverCalculationServiceGrpc.DriverCalculationServiceBlockingStub stub;

        DriverCalculationHandoff(ChannelRegistry channels) {
            this.stub = DriverCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.drivers.v1.DriverCalculationService"));
        }

        @Override
        public void push(Snapshot snapshot) {
            stub.explainDriverCalculation(ExplainDriverCalculationRequest.newBuilder()
                    .setDriverId(snapshot.message())
                    .setDriver(Driver.newBuilder().setDriverId(snapshot.description()))
                    .build());
        }
    }

    /** Passes snapshots to acme.customers.v1.CustomerWorkflowService. */
    static final class CustomerWorkflowHandoff implements Handoff {
        private final CustomerWorkflowServiceGrpc.CustomerWorkflowServiceBlockingStub stub;

        CustomerWorkflowHandoff(ChannelRegistry channels) {
            this.stub = CustomerWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.CustomerWorkflowService"));
        }

        @Override
        public void push(Snapshot snapshot) {
            stub.signalCustomerWorkflow(SignalCustomerWorkflowRequest.newBuilder()
                    .setDetails(SignalCustomerWorkflowRequest.Details.newBuilder().setStep(snapshot.description()).setInitiatedBy(snapshot.message()))
                    .build());
        }
    }

    /** Passes snapshots to acme.suppliers.v1.SupplierContractWorkflowService. */
    static final class SupplierContractWorkflowHandoff implements Handoff {
        private final SupplierContractWorkflowServiceGrpc.SupplierContractWorkflowServiceBlockingStub stub;

        SupplierContractWorkflowHandoff(ChannelRegistry channels) {
            this.stub = SupplierContractWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.suppliers.v1.SupplierContractWorkflowService"));
        }

        @Override
        public void push(Snapshot snapshot) {
            stub.cancelSupplierContractWorkflow(CancelSupplierContractWorkflowRequest.newBuilder()
                    .setSupplierContract(SupplierContract.newBuilder().setNumber(snapshot.message()))
                    .setDetails(CancelSupplierContractWorkflowRequest.Details.newBuilder().setInitiatedBy(snapshot.description()))
                    .build());
        }
    }

    /** Passes snapshots to acme.risk.v1.RiskRegisterService. */
    static final class RiskRegisterHandoff implements Handoff {
        private final RiskRegisterServiceGrpc.RiskRegisterServiceBlockingStub stub;

        RiskRegisterHandoff(ChannelRegistry channels) {
            this.stub = RiskRegisterServiceGrpc.newBlockingStub(channels.lookup("acme.risk.v1.RiskRegisterService"));
        }

        @Override
        public void push(Snapshot snapshot) {
            stub.deleteRiskRegister(DeleteRiskRegisterRequest.newBuilder().setEtag(snapshot.message()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = AudienceServiceGrpc.newBlockingStub(channels.lookup("acme.audiences.v1.AudienceService"));
        var reply = upstream.getAudience(GetAudienceRequest.newBuilder().setAudienceId("live-relay-audience-description").build());
        Snapshot snapshot = new Snapshot(reply.getAudience().getDescription(), reply.getResult().getMessage());
        Map<String, Handoff> registry = Map.of(
                "driver-calculation", new DriverCalculationHandoff(channels),
                "customer-workflow", new CustomerWorkflowHandoff(channels),
                "supplier-contract-workflow", new SupplierContractWorkflowHandoff(channels),
                "risk-register", new RiskRegisterHandoff(channels));
        Handoff handoff = registry.get(System.getenv("RELAY_AUDIENCE_DESCRIPTION_TARGET"));
        if (handoff == null) {
            return;
        }
        handoff.push(snapshot);
    }
}
