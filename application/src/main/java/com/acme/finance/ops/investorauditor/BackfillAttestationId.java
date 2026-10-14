package com.acme.finance.ops.investorauditor;

import com.acme.common.v1.PageRequest;
import com.acme.compliance.v1.AttestationApprovalServiceGrpc;
import com.acme.compliance.v1.EscalateAttestationRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.CoverageReportingServiceGrpc;
import com.acme.insurance.v1.ListCoverageReportsRequest;
import com.acme.payroll.v1.PayStub;
import com.acme.payroll.v1.PayStubApprovalServiceGrpc;
import com.acme.payroll.v1.SubmitPayStubRequest;
import com.acme.suppliers.v1.ListSuppliersRequest;
import com.acme.suppliers.v1.SupplierServiceGrpc;
import java.util.Map;

/** Reads acme.compliance.v1.AttestationApprovalService/EscalateAttestation and hands what it keeps to the target of its kind. */
final class BackfillAttestationId {
    private BackfillAttestationId() {}

    /** What the job keeps of each EscalateAttestation response. */
    record Row(String attestationId, String number, String notes, String message) {}

    /** Where the job hands each entry. */
    interface Target {
        void send(Row entry);
    }

    /** Passes entries to acme.insurance.v1.CoverageReportingService. */
    static final class CoverageReportingTarget implements Target {
        private final CoverageReportingServiceGrpc.CoverageReportingServiceBlockingStub stub;

        CoverageReportingTarget(ChannelRegistry channels) {
            this.stub = CoverageReportingServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.CoverageReportingService"));
        }

        @Override
        public void send(Row entry) {
            stub.listCoverageReports(ListCoverageReportsRequest.newBuilder()
                    .setFilter(ListCoverageReportsRequest.Filter.newBuilder().setRegion(entry.message()))
                    .setPage(PageRequest.newBuilder().setPageToken(entry.notes()))
                    .build());
        }
    }

    /** Writes entries to acme.suppliers.v1.SupplierService. */
    static final class SupplierTarget implements Target {
        private final SupplierServiceGrpc.SupplierServiceBlockingStub stub;

        SupplierTarget(ChannelRegistry channels) {
            this.stub = SupplierServiceGrpc.newBlockingStub(channels.lookup("acme.suppliers.v1.SupplierService"));
        }

        @Override
        public void send(Row entry) {
            stub.listSuppliers(ListSuppliersRequest.newBuilder()
                    .setFilter(ListSuppliersRequest.Filter.newBuilder().setQuery(entry.attestationId()))
                    .build());
        }
    }

    /** Passes entries to acme.payroll.v1.PayStubApprovalService. */
    static final class PayStubApprovalTarget implements Target {
        private final PayStubApprovalServiceGrpc.PayStubApprovalServiceBlockingStub stub;

        PayStubApprovalTarget(ChannelRegistry channels) {
            this.stub = PayStubApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.PayStubApprovalService"));
        }

        @Override
        public void send(Row entry) {
            stub.submitPayStub(SubmitPayStubRequest.newBuilder()
                    .setPayStub(PayStub.newBuilder().setPayStubId(entry.notes()).setNumber(entry.number()))
                    .setPayStubId(entry.attestationId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = AttestationApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.AttestationApprovalService"));
        var response = origin.escalateAttestation(EscalateAttestationRequest.newBuilder().setReason("nightly-backfill-attestation-id").build());
        Row entry = new Row(
                response.getAttestation().getAttestationId(),
                response.getAttestation().getNumber(),
                response.getAttestation().getNotes(),
                response.getResult().getMessage());
        Map<String, Target> registry = Map.of(
                "coverage-reporting", new CoverageReportingTarget(channels),
                "supplier", new SupplierTarget(channels),
                "pay-stub-approval", new PayStubApprovalTarget(channels));
        registry.get("supplier").send(entry);
    }
}
