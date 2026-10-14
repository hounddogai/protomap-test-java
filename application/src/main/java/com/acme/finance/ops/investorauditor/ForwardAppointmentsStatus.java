package com.acme.finance.ops.investorauditor;

import com.acme.accounting.v1.AllocationApprovalServiceGrpc;
import com.acme.accounting.v1.ListPendingAllocationsRequest;
import com.acme.appointments.v1.AppointmentQueryServiceGrpc;
import com.acme.appointments.v1.BrowseAppointmentsRequest;
import com.acme.compliance.v1.ExplainSanctionCalculationRequest;
import com.acme.compliance.v1.Sanction;
import com.acme.compliance.v1.SanctionCalculationServiceGrpc;
import com.acme.contracts.v1.Contract;
import com.acme.contracts.v1.ContractWorkflowServiceGrpc;
import com.acme.contracts.v1.ResumeContractWorkflowRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.ratelimiting.v1.GetRateLimitRatesRequest;
import com.acme.ratelimiting.v1.RateLimitCalculationServiceGrpc;

/** Reads acme.appointments.v1.AppointmentQueryService/BrowseAppointments and hands what it keeps to the handoff of its kind. */
final class ForwardAppointmentsStatus {
    private ForwardAppointmentsStatus() {}

    /** What the job keeps of each BrowseAppointments response. */
    record Row(String status, String message, String correlationId) {}

    /** Hands each snapshot on, after noting it. */
    abstract static class Handoff {
        final void send(Row snapshot) {
            System.out.println("handing off " + snapshot.status());
            perform(snapshot);
        }

        protected abstract void perform(Row snapshot);
    }

    /** Passes snapshots to acme.compliance.v1.SanctionCalculationService. */
    static final class SanctionCalculationHandoff extends Handoff {
        private final SanctionCalculationServiceGrpc.SanctionCalculationServiceBlockingStub stub;

        SanctionCalculationHandoff(ChannelRegistry channels) {
            this.stub = SanctionCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.SanctionCalculationService"));
        }

        @Override
        protected void perform(Row snapshot) {
            stub.explainSanctionCalculation(ExplainSanctionCalculationRequest.newBuilder()
                    .setSanction(Sanction.newBuilder().setName(snapshot.status()))
                    .setSanctionId(snapshot.message())
                    .build());
        }
    }

    /** Passes snapshots to acme.contracts.v1.ContractWorkflowService. */
    static final class ContractWorkflowHandoff extends Handoff {
        private final ContractWorkflowServiceGrpc.ContractWorkflowServiceBlockingStub stub;

        ContractWorkflowHandoff(ChannelRegistry channels) {
            this.stub = ContractWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.contracts.v1.ContractWorkflowService"));
        }

        @Override
        protected void perform(Row snapshot) {
            stub.resumeContractWorkflow(ResumeContractWorkflowRequest.newBuilder()
                    .setContract(Contract.newBuilder().setNotes(snapshot.correlationId()).setContractId(snapshot.message()))
                    .setContractId(snapshot.status())
                    .build());
        }
    }

    /** Hands snapshots to acme.accounting.v1.AllocationApprovalService. */
    static final class AllocationApprovalHandoff extends Handoff {
        private final AllocationApprovalServiceGrpc.AllocationApprovalServiceBlockingStub stub;

        AllocationApprovalHandoff(ChannelRegistry channels) {
            this.stub = AllocationApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.accounting.v1.AllocationApprovalService"));
        }

        @Override
        protected void perform(Row snapshot) {
            stub.listPendingAllocations(ListPendingAllocationsRequest.newBuilder()
                    .setFilter(ListPendingAllocationsRequest.Filter.newBuilder().setQuery(snapshot.message()).setOwnerId(snapshot.status()).setRegion(snapshot.correlationId()))
                    .build());
        }
    }

    /** Hands snapshots to acme.ratelimiting.v1.RateLimitCalculationService. */
    static final class RateLimitCalculationHandoff extends Handoff {
        private final RateLimitCalculationServiceGrpc.RateLimitCalculationServiceBlockingStub stub;

        RateLimitCalculationHandoff(ChannelRegistry channels) {
            this.stub = RateLimitCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.ratelimiting.v1.RateLimitCalculationService"));
        }

        @Override
        protected void perform(Row snapshot) {
            stub.getRateLimitRates(GetRateLimitRatesRequest.newBuilder().setRateLimitId(snapshot.status()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = AppointmentQueryServiceGrpc.newBlockingStub(channels.lookup("acme.appointments.v1.AppointmentQueryService"));
        var response = origin.browseAppointments(BrowseAppointmentsRequest.newBuilder().setOrderBy("nightly-forward-appointments-status").build());
        Row snapshot = new Row(
                response.getResult().getStatus(),
                response.getResult().getMessage(),
                Text.normalize(response.getResult().getCorrelationId()));
        Handoff handoff = new SanctionCalculationHandoff(channels);
        handoff.send(snapshot);
    }
}
