package com.acme.finance.ops.creditreconciler;

import com.acme.certificates.v1.BrowseCertificatesRequest;
import com.acme.certificates.v1.CertificateQueryServiceGrpc;
import com.acme.compliance.v1.AttestationApprovalServiceGrpc;
import com.acme.compliance.v1.DelegateAttestationApprovalRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.invoicing.v1.EInvoice;
import com.acme.invoicing.v1.EInvoiceLifecycleServiceGrpc;
import com.acme.invoicing.v1.ScheduleEInvoiceExpiryRequest;
import com.acme.performers.v1.ClonePerformerRequest;
import com.acme.performers.v1.Performer;
import com.acme.performers.v1.PerformerServiceGrpc;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.compliance.v1.AttestationApprovalService/DelegateAttestationApproval and hands what it keeps to the handoff of its kind. */
final class MirrorAttestationApprovalStatus {
    private MirrorAttestationApprovalStatus() {}

    /** What the job keeps of each DelegateAttestationApproval response. */
    record Row(String status, String referenceId) {}

    /** Where the job hands each entry. */
    interface Handoff {
        void deliver(Row entry);
    }

    /** Passes entries to acme.performers.v1.PerformerService. */
    static final class PerformerHandoff implements Handoff {
        private final PerformerServiceGrpc.PerformerServiceBlockingStub stub;

        PerformerHandoff(ChannelRegistry channels) {
            this.stub = PerformerServiceGrpc.newBlockingStub(channels.lookup("acme.performers.v1.PerformerService"));
        }

        @Override
        public void deliver(Row entry) {
            stub.clonePerformer(ClonePerformerRequest.newBuilder()
                    .setPerformer(Performer.newBuilder().setPerformerId(entry.referenceId()))
                    .setRequestId(entry.status())
                    .build());
        }
    }

    /** Sends entries to acme.invoicing.v1.EInvoiceLifecycleService. */
    static final class EInvoiceLifecycleHandoff implements Handoff {
        private final EInvoiceLifecycleServiceGrpc.EInvoiceLifecycleServiceBlockingStub stub;

        EInvoiceLifecycleHandoff(ChannelRegistry channels) {
            this.stub = EInvoiceLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.EInvoiceLifecycleService"));
        }

        @Override
        public void deliver(Row entry) {
            stub.scheduleEInvoiceExpiry(ScheduleEInvoiceExpiryRequest.newBuilder()
                    .setEInvoice(EInvoice.newBuilder().setNumber(entry.status()))
                    .setEInvoiceId(entry.referenceId())
                    .build());
        }
    }

    /** Hands entries to acme.certificates.v1.CertificateQueryService. */
    static final class CertificateQueryHandoff implements Handoff {
        private final CertificateQueryServiceGrpc.CertificateQueryServiceBlockingStub stub;

        CertificateQueryHandoff(ChannelRegistry channels) {
            this.stub = CertificateQueryServiceGrpc.newBlockingStub(channels.lookup("acme.certificates.v1.CertificateQueryService"));
        }

        @Override
        public void deliver(Row entry) {
            stub.browseCertificates(BrowseCertificatesRequest.newBuilder()
                    .setFilter(BrowseCertificatesRequest.Filter.newBuilder().setOwnerId(entry.referenceId()))
                    .setOrderBy(entry.status())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = AttestationApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.AttestationApprovalService"));
        var found = origin.delegateAttestationApproval(DelegateAttestationApprovalRequest.newBuilder().setReason("primary-mirror-attestation-approval-status").build());
        Row entry = new Row(Text.normalize(found.getResult().getStatus()), found.getOutcome().getReferenceId());
        Map<String, Supplier<Handoff>> factories = Map.of(
                "performer", () -> new PerformerHandoff(channels),
                "e-invoice-lifecycle", () -> new EInvoiceLifecycleHandoff(channels),
                "certificate-query", () -> new CertificateQueryHandoff(channels));
        factories.get("e-invoice-lifecycle").get().deliver(entry);
    }
}
