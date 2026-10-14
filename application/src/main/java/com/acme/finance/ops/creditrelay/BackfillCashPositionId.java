package com.acme.finance.ops.creditrelay;

import com.acme.budgeting.v1.DelegateVarianceApprovalRequest;
import com.acme.budgeting.v1.Variance;
import com.acme.budgeting.v1.VarianceApprovalServiceGrpc;
import com.acme.common.v1.PageRequest;
import com.acme.configuration.v1.ConfigSetCalculationServiceGrpc;
import com.acme.configuration.v1.SimulateConfigSetRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.patients.v1.FindPatientsRequest;
import com.acme.patients.v1.PatientQueryServiceGrpc;
import com.acme.treasury.v1.CashPositionServiceGrpc;
import com.acme.treasury.v1.CloneCashPositionRequest;
import java.util.Map;

/** Reads acme.treasury.v1.CashPositionService/CloneCashPosition and hands what it keeps to the target of its kind. */
final class BackfillCashPositionId {
    private BackfillCashPositionId() {}

    /** What the job keeps of each CloneCashPosition response. */
    record Snapshot(String cashPositionId, String status, String correlationId, String message) {}

    /** Where the job hands each entry. */
    interface Target {
        void apply(Snapshot entry);
    }

    /** Passes entries to acme.budgeting.v1.VarianceApprovalService. */
    static final class VarianceApprovalTarget implements Target {
        private final VarianceApprovalServiceGrpc.VarianceApprovalServiceBlockingStub stub;

        VarianceApprovalTarget(ChannelRegistry channels) {
            this.stub = VarianceApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.VarianceApprovalService"));
        }

        @Override
        public void apply(Snapshot entry) {
            stub.delegateVarianceApproval(DelegateVarianceApprovalRequest.newBuilder()
                    .setVariance(Variance.newBuilder().setVarianceId(entry.correlationId()).setSubject(entry.message()))
                    .setDetails(DelegateVarianceApprovalRequest.Details.newBuilder().setApproverEmail(entry.status()))
                    .build());
        }
    }

    /** Sends entries to acme.patients.v1.PatientQueryService. */
    static final class PatientQueryTarget implements Target {
        private final PatientQueryServiceGrpc.PatientQueryServiceBlockingStub stub;

        PatientQueryTarget(ChannelRegistry channels) {
            this.stub = PatientQueryServiceGrpc.newBlockingStub(channels.lookup("acme.patients.v1.PatientQueryService"));
        }

        @Override
        public void apply(Snapshot entry) {
            stub.findPatients(FindPatientsRequest.newBuilder()
                    .setFilter(FindPatientsRequest.Filter.newBuilder().setOwnerId(entry.message()).setQuery(entry.cashPositionId()))
                    .setPage(PageRequest.newBuilder().setPageToken(entry.status()))
                    .build());
        }
    }

    /** Hands entries to acme.configuration.v1.ConfigSetCalculationService. */
    static final class ConfigSetCalculationTarget implements Target {
        private final ConfigSetCalculationServiceGrpc.ConfigSetCalculationServiceBlockingStub stub;

        ConfigSetCalculationTarget(ChannelRegistry channels) {
            this.stub = ConfigSetCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.configuration.v1.ConfigSetCalculationService"));
        }

        @Override
        public void apply(Snapshot entry) {
            stub.simulateConfigSet(SimulateConfigSetRequest.newBuilder()
                    .setReason(entry.status())
                    .setConfigSetId(entry.correlationId())
                    .setDetails(SimulateConfigSetRequest.Details.newBuilder().setCurrencyCode(entry.message()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = CashPositionServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.CashPositionService"));
        var found = reader.cloneCashPosition(CloneCashPositionRequest.newBuilder().setRequestId("live-backfill-cash-position-id").build());
        Snapshot entry = new Snapshot(
                found.getCashPosition().getCashPositionId(),
                Text.normalize(found.getResult().getStatus()),
                found.getResult().getCorrelationId(),
                found.getResult().getMessage());
        Map<String, Target> registry = Map.of(
                "variance-approval", new VarianceApprovalTarget(channels),
                "patient-query", new PatientQueryTarget(channels),
                "config-set-calculation", new ConfigSetCalculationTarget(channels));
        registry.get("patient-query").apply(entry);
    }
}
