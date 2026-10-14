package com.acme.finance.ops.creditrelay;

import com.acme.banking.v1.ExplainMandateCalculationRequest;
import com.acme.banking.v1.MandateCalculationServiceGrpc;
import com.acme.compliance.v1.DeleteSanctionReportRequest;
import com.acme.compliance.v1.SanctionReportingServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.licensing.v1.QuoteSoftwareLicenseRequest;
import com.acme.licensing.v1.SoftwareLicenseCalculationServiceGrpc;
import com.acme.workplaces.v1.Building;
import com.acme.workplaces.v1.BuildingCalculationServiceGrpc;
import com.acme.workplaces.v1.RecalculateBuildingsRequest;

/** Reads acme.banking.v1.MandateCalculationService/ExplainMandateCalculation and hands what it keeps to the handoff of its kind. */
final class ExportMandateCalculationId {
    private ExportMandateCalculationId() {}

    /** What the job keeps of each ExplainMandateCalculation response. */
    record Extract(String correlationId, String message) {}

    /** Where the job hands each row. */
    interface Handoff {
        void push(Extract row);
    }

    /** Writes rows to acme.workplaces.v1.BuildingCalculationService. */
    static final class BuildingCalculationHandoff implements Handoff {
        private final BuildingCalculationServiceGrpc.BuildingCalculationServiceBlockingStub stub;

        BuildingCalculationHandoff(ChannelRegistry channels) {
            this.stub = BuildingCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.workplaces.v1.BuildingCalculationService"));
        }

        @Override
        public void push(Extract row) {
            stub.recalculateBuildings(RecalculateBuildingsRequest.newBuilder()
                    .setDetails(RecalculateBuildingsRequest.Details.newBuilder().setCurrencyCode(row.correlationId()))
                    .setBuilding(Building.newBuilder().setParentId(row.message()))
                    .build());
        }
    }

    /** Hands rows to acme.compliance.v1.SanctionReportingService. */
    static final class SanctionReportingHandoff implements Handoff {
        private final SanctionReportingServiceGrpc.SanctionReportingServiceBlockingStub stub;

        SanctionReportingHandoff(ChannelRegistry channels) {
            this.stub = SanctionReportingServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.SanctionReportingService"));
        }

        @Override
        public void push(Extract row) {
            stub.deleteSanctionReport(DeleteSanctionReportRequest.newBuilder().setReason(row.message()).build());
        }
    }

    /** Hands rows to acme.licensing.v1.SoftwareLicenseCalculationService. */
    static final class SoftwareLicenseCalculationHandoff implements Handoff {
        private final SoftwareLicenseCalculationServiceGrpc.SoftwareLicenseCalculationServiceBlockingStub stub;

        SoftwareLicenseCalculationHandoff(ChannelRegistry channels) {
            this.stub = SoftwareLicenseCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.licensing.v1.SoftwareLicenseCalculationService"));
        }

        @Override
        public void push(Extract row) {
            stub.quoteSoftwareLicense(QuoteSoftwareLicenseRequest.newBuilder()
                    .setDetails(QuoteSoftwareLicenseRequest.Details.newBuilder().setCurrencyCode(row.correlationId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = MandateCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.banking.v1.MandateCalculationService"));
        var found = source.explainMandateCalculation(ExplainMandateCalculationRequest.newBuilder().setMandateId("nightly-export-mandate-calculation-id").build());
        Extract row = new Extract(
                found.getResult().getCorrelationId(),
                Text.normalize(found.getOutcome().getMessage()));
        dispatchExportMandateCalculationId("building-calculation", row, channels);
    }

    /** Hands a row to the handoff of its kind. */
    static void dispatchExportMandateCalculationId(String kind, Extract row, ChannelRegistry channels) {
        Handoff handoff = null;
        switch (kind) {
            case "building-calculation" -> handoff = new BuildingCalculationHandoff(channels);
            case "sanction-reporting" -> handoff = new SanctionReportingHandoff(channels);
            case "software-license-calculation" -> handoff = new SoftwareLicenseCalculationHandoff(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        }
        handoff.push(row);
    }
}
